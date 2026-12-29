package sh.aki.servertransfer.net;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.function.BiFunction;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/** Pings servers in the background and remembers the last answer per address. */
public final class StatusService {

    private record Entry(ServerStatus status, long at) {
    }

    private static final long LOOKUP_MS = 3000;

    private final ExecutorService pool;
    private final Map<ServerAddress, Entry> cache = new ConcurrentHashMap<>();
    private final Map<ServerAddress, CompletableFuture<ServerStatus>> inFlight = new ConcurrentHashMap<>();
    private volatile int timeoutMs;
    private final BiFunction<ServerAddress, Integer, ServerStatus> ping;

    /** One thread for each ping under way, so servers that do not answer never hold up the others. */
    public StatusService(int timeoutMs) {
        this(timeoutMs, StatusPinger::ping);
    }

    StatusService(int timeoutMs, BiFunction<ServerAddress, Integer, ServerStatus> ping) {
        this.ping = ping;
        AtomicInteger n = new AtomicInteger();
        this.pool = new ThreadPoolExecutor(0, 32, 30, TimeUnit.SECONDS, new SynchronousQueue<>(), r -> {
            Thread t = new Thread(r, "ServerTransfer-ping-" + n.incrementAndGet());
            t.setDaemon(true);
            return t;
        });
        this.timeoutMs = timeoutMs;
    }

    public void setTimeout(int timeoutMs) {
        this.timeoutMs = timeoutMs;
    }

    public Optional<ServerStatus> cached(ServerAddress address) {
        return Optional.ofNullable(cache.get(address)).map(Entry::status);
    }

    public boolean isFresh(ServerAddress address, long maxAgeMs) {
        Entry e = cache.get(address);
        return e != null && System.currentTimeMillis() - e.at() <= maxAgeMs;
    }

    /** The cached status if it is recent enough, otherwise a new ping (shared with any ping already running). */
    public synchronized CompletableFuture<ServerStatus> get(ServerAddress address, long maxAgeMs) {
        var previous = inFlight.get(address);
        // A waiting caller can wake up before the completion callback gets this lock.
        if (previous != null && previous.isDone() && inFlight.remove(address, previous)
                && !previous.isCompletedExceptionally() && previous.getNow(null) != null) {
            cache.put(address, new Entry(previous.getNow(null), System.currentTimeMillis()));
        }
        Entry e = cache.get(address);
        if (e != null && System.currentTimeMillis() - e.at() <= maxAgeMs) {
            return CompletableFuture.completedFuture(e.status());
        }
        CompletableFuture<ServerStatus> created = new CompletableFuture<>();
        CompletableFuture<ServerStatus> running = inFlight.putIfAbsent(address, created);
        if (running != null) {
            return running;
        }
        created.whenComplete((result, error) -> {
            synchronized (this) {
                if (inFlight.remove(address, created) && result != null)
                    cache.put(address, new Entry(result, System.currentTimeMillis()));
            }
        });
        try {
            pool.execute(() -> {
                ServerStatus result = ServerStatus.offline();
                try {
                    result = ping.apply(address, timeoutMs);
                } finally {
                    created.complete(result);
                }
            });
            // Looking up a name has no time limit of its own.
            created.completeOnTimeout(ServerStatus.offline(), 2L * timeoutMs + LOOKUP_MS, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException rejected) {
            created.complete(ServerStatus.offline());
        }
        return created;
    }

    public synchronized void clear() {
        cache.clear();
        var stale = List.copyOf(inFlight.values());
        inFlight.clear();
        stale.forEach(f -> f.complete(ServerStatus.offline()));
    }

    public void shutdown() {
        clear();
        pool.shutdownNow();
    }
}
