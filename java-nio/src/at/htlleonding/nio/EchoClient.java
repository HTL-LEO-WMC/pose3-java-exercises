package at.htlleonding.nio;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;

/** A blocking client: sends three lines, prints the echo of each, the last line stops the server. */
public class EchoClient {

    public static void main(String[] args) throws IOException {
        int port = args.length > 0 ? Integer.parseInt(args[0]) : 8080;
        String[] lines = { "hello", "Grüße aus Leonding", "shutdown" };

        try (SocketChannel channel = SocketChannel.open(new InetSocketAddress("localhost", port))) {
            ByteBuffer buf = ByteBuffer.allocate(1024);
            for (String line : lines) {
                channel.write(StandardCharsets.UTF_8.encode(line + "\n"));
                buf.clear();
                int n = channel.read(buf);                         // blocking: waits for the echo
                buf.flip();
                System.out.print("echo (" + n + " bytes): " + StandardCharsets.UTF_8.decode(buf));
            }
        }
    }
}
