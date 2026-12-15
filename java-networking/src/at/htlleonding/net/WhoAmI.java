package at.htlleonding.net;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class WhoAmI {

    public static void main(String[] args) throws UnknownHostException {
        InetAddress loopback = InetAddress.getLoopbackAddress();
        System.out.println("loopback:  " + loopback);

        InetAddress local = InetAddress.getLocalHost();
        System.out.println("this host: " + local.getHostName() + " -> " + local.getHostAddress());

        String name = args.length > 0 ? args[0] : "localhost";
        try {
            for (InetAddress address : InetAddress.getAllByName(name)) {
                System.out.println("lookup:    " + name + " -> " + address.getHostAddress());
            }
        } catch (UnknownHostException e) {
            System.out.println("lookup:    " + name + " -> unknown host");
        }
    }
}
