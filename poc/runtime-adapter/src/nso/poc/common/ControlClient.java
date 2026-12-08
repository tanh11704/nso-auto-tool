package nso.poc.common;

import java.io.IOException;
import java.net.StandardProtocolFamily;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

/** One request = one line, one response = one JSON line, over a Unix Domain Socket. */
public final class ControlClient {
    private ControlClient() {}

    public static String call(Path socket, String command, long timeoutMs) throws IOException {
        return call(socket, command, timeoutMs, 1 << 20);
    }
    /** maxBytes: largest accepted response (frames of a large screen exceed the default 1 MiB). */
    public static String call(Path socket, String command, long timeoutMs, int maxBytes) throws IOException {
        try (SocketChannel ch = SocketChannel.open(StandardProtocolFamily.UNIX)) {
            ch.connect(UnixDomainSocketAddress.of(socket));
            ByteBuffer request = ByteBuffer.wrap((command + "\n").getBytes(StandardCharsets.UTF_8));
            while (request.hasRemaining()) ch.write(request);
            ch.configureBlocking(false);
            ByteBuffer buf = ByteBuffer.allocate(Math.min(maxBytes, 1 << 20));
            long deadline = System.nanoTime() + timeoutMs * 1_000_000L;
            while (System.nanoTime() < deadline) {
                if (!buf.hasRemaining()) {
                    if (buf.capacity() >= maxBytes) throw new IOException("control response larger than " + maxBytes + " bytes");
                    ByteBuffer bigger = ByteBuffer.allocate((int) Math.min((long) maxBytes, buf.capacity() * 2L));
                    buf.flip(); bigger.put(buf); buf = bigger;
                }
                int n = ch.read(buf);
                if (n < 0) break;
                if (n > 0 && buf.get(buf.position() - 1) == '\n') break;
                if (n == 0) {
                    try { Thread.sleep(5); } catch (InterruptedException e) { Thread.currentThread().interrupt(); throw new IOException("interrupted"); }
                }
            }
            buf.flip();
            String s = StandardCharsets.UTF_8.decode(buf).toString().trim();
            if (s.isEmpty() || !s.endsWith("}")) throw new IOException("incomplete control response within " + timeoutMs + " ms");
            return s;
        }
    }
}
