package sh.aki.servertransfer.net;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;

/** Blocking status ping. Call it off the main thread. */
public final class StatusPinger {

    private StatusPinger() {
    }

    public static ServerStatus ping(ServerAddress address, int timeoutMs) {
        try {
            InetSocketAddress target = SrvResolver.resolve(address);
            if (target.isUnresolved()) {
                return ServerStatus.offline();
            }
            return ping(target, address.host(), address.port(), timeoutMs);
        } catch (IOException | RuntimeException e) {
            return ServerStatus.offline();
        }
    }

    static ServerStatus ping(InetSocketAddress target, String handshakeHost, int handshakePort, int timeoutMs)
            throws IOException {
        long start = System.nanoTime();
        try (Socket socket = new Socket()) {
            socket.setSoTimeout(timeoutMs);
            socket.setTcpNoDelay(true);
            socket.connect(target, timeoutMs);
            OutputStream out = socket.getOutputStream();
            out.write(StatusProtocol.statusRequest(handshakeHost, handshakePort));
            out.flush();
            String json = StatusProtocol.readStatusJson(new LimitedInput(socket, timeoutMs));
            long latency = (System.nanoTime() - start) / 1_000_000;
            return StatusProtocol.parse(json, latency);
        }
    }

    /** The whole answer has to arrive in time, not only the next byte of it. */
    private static final class LimitedInput extends FilterInputStream {

        private final Socket socket;
        private final long end;

        LimitedInput(Socket socket, int timeoutMs) throws IOException {
            super(socket.getInputStream());
            this.socket = socket;
            this.end = System.nanoTime() + timeoutMs * 1_000_000L;
        }

        private void limit() throws IOException {
            long left = (end - System.nanoTime()) / 1_000_000;
            if (left <= 0) {
                throw new SocketTimeoutException("the answer took too long");
            }
            socket.setSoTimeout((int) left);
        }

        @Override
        public int read() throws IOException {
            limit();
            return super.read();
        }

        @Override
        public int read(byte[] b, int off, int len) throws IOException {
            limit();
            return super.read(b, off, len);
        }
    }
}
