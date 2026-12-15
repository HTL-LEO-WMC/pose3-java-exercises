package at.htlleonding.net;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

public class UriDemo {

    public static void main(String[] args) throws MalformedURLException {
        URI uri = URI.create("https://api.github.com:8443/repos/openjdk/jdk?page=2#readme");
        System.out.println("scheme:   " + uri.getScheme());
        System.out.println("host:     " + uri.getHost());
        System.out.println("port:     " + uri.getPort());
        System.out.println("path:     " + uri.getPath());
        System.out.println("query:    " + uri.getQuery());
        System.out.println("fragment: " + uri.getFragment());

        URI relative = uri.resolve("/users/ada");
        System.out.println("resolved: " + relative);

        URL url = uri.toURL();                              // the way to build a URL since Java 20
        System.out.println("url:      " + url.getProtocol() + " " + url.getDefaultPort());
    }
}
