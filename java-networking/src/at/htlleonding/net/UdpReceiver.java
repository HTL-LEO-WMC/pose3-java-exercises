package at.htlleonding.net;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;

import static java.nio.charset.StandardCharsets.UTF_8;

public class UdpReceiver {

    public static void main(String[] args) throws IOException {
        try (DatagramSocket socket = new DatagramSocket(new InetSocketAddress("0.0.0.0", 8181))) {
            System.out.println("udp receiver on " + socket.getLocalPort());
            byte[] buffer = new byte[1024];                          // must be big enough
            while (true) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);                              // blocks for one packet
                String message = new String(packet.getData(), 0, packet.getLength(), UTF_8);
                System.out.printf("received [%s] %d bytes from %s:%d%n",
                        message, packet.getLength(), packet.getAddress().getHostAddress(), packet.getPort());

                byte[] reply = ("got " + packet.getLength() + " bytes").getBytes(UTF_8);
                socket.send(new DatagramPacket(reply, reply.length, packet.getSocketAddress()));
            }
        }
    }
}
