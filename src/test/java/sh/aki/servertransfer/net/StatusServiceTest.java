package sh.aki.servertransfer.net;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StatusServiceTest {
    @Test
    void stalePingCannotReplaceASecondAnswer() throws Exception {
        var first = new CountDownLatch(1);
        var release = new CountDownLatch(1);
        var calls = new AtomicInteger();
        var address = new ServerAddress("localhost", 25565, false);
        var service = new StatusService(1, (a, timeout) -> {
            if (calls.getAndIncrement() == 0) {
                first.countDown();
                try { release.await(10, TimeUnit.SECONDS); }
                catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                return ServerStatus.offline();
            }
            return new ServerStatus(true, 1, 5, 1, "ok");
        });
        try {
            var old = service.get(address, 0);
            assertTrue(first.await(2, TimeUnit.SECONDS));
            assertFalse(old.get(6, TimeUnit.SECONDS).online());
            var fresh = service.get(address, -1);
            assertNotSame(old, fresh);
            assertTrue(fresh.get(2, TimeUnit.SECONDS).online());
            release.countDown();
            assertTrue(service.get(address, 10000).join().online());
            service.clear();
            assertTrue(service.cached(address).isEmpty());
        } finally {
            release.countDown();
            service.shutdown();
        }
    }
}
