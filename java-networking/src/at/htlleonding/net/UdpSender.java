package at.htlleonding.net;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.SocketTimeoutException;

import static java.nio.charset.StandardCharsets.UTF_8;

public class UdpSender {

    public static void main(String[] args) throws IOException {
        String host = args.length > 0 ? args[0] : "localhost";
        String text = args.length > 1 ? args[1] : "hello over udp";

        try (DatagramSocket socket = new DatagramSocket()) {         // unbound: any free port
            byte[] payload = text.getBytes(UTF_8);
            socket.send(new DatagramPacket(payload, payload.length, new InetSocketAddress(host, 8181)));
            System.out.printf("sent %d bytes from port %d%n", payload.length, socket.getLocalPort());

            socket.setSoTimeout(2_000);                               // a reply is not guaranteed
            byte[] buffer = new byte[1024];
            DatagramPacket reply = new DatagramPacket(buffer, buffer.length);
            try {
                socket.receive(reply);
                System.out.println("reply: " + new String(reply.getData(), 0, reply.getLength(), UTF_8));
            } catch (SocketTimeoutException e) {
                System.out.println("no reply within two seconds, nobody there or the packet was lost");
            }
        }
    }
}
