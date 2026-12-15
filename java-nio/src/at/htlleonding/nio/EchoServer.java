package at.htlleonding.nio;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;

/** One thread, any number of clients. Stops when a client sends "shutdown" or after 30 idle seconds. */
public class EchoServer {

    public static void main(String[] args) throws IOException {
        int port = args.length > 0 ? Integer.parseInt(args[0]) : 8080;
        boolean running = true;
        int served = 0;

        try (Selector selector = Selector.open();
             ServerSocketChannel server = ServerSocketChannel.open()) {
            server.bind(new InetSocketAddress(port));
            server.configureBlocking(false);
            server.register(selector, SelectionKey.OP_ACCEPT);
            System.out.println("echo server listening on port " + port);

            while (running) {
                if (selector.select(30_000) == 0) {                     // sleep until something is ready
                    System.out.println("idle for 30 seconds, stopping");
                    break;
                }
                Iterator<SelectionKey> keys = selector.selectedKeys().iterator();
                while (keys.hasNext()) {
                    SelectionKey key = keys.next();
                    keys.remove();                                      // or it stays "ready" forever

                    if (key.isAcceptable()) {
                        SocketChannel client = server.accept();
                        client.configureBlocking(false);
                        client.register(selector, SelectionKey.OP_READ, ByteBuffer.allocate(1024));
                        served++;
                        System.out.println("client " + served + " connected from " + client.getRemoteAddress());
                    } else if (key.isReadable()) {
                        SocketChannel client = (SocketChannel) key.channel();
                        ByteBuffer buf = (ByteBuffer) key.attachment();
                        int n = client.read(buf);
                        if (n == -1) {                                  // the client closed
                            System.out.println("client disconnected");
                            client.close();                             // also cancels the key
                            continue;
                        }
                        buf.flip();
                        String text = StandardCharsets.UTF_8.decode(buf.duplicate()).toString();
                        System.out.print("received: " + text);
                        if (text.trim().equals("shutdown")) {
                            running = false;
                        }
                        while (buf.hasRemaining()) {
                            client.write(buf);                          // echo back what arrived
                        }
                        buf.clear();
                    }
                }
            }
            System.out.println("server stopped after " + served + " client(s)");
        }
    }
}
