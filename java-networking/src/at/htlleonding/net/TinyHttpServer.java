package at.htlleonding.net;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.time.LocalTime;

import static java.nio.charset.StandardCharsets.UTF_8;

/**
 * A minimal HTTP server from the JDK's own jdk.httpserver module, so that the
 * HttpTool has something to POST to when the internet is not available.
 *
 * GET  /time   -> {"time":"10:15:42"}
 * POST /echo   -> {"received":<the body you sent>}
 */
public class TinyHttpServer {

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8090), 0);

        server.createContext("/time", exchange -> {
            String json = "{\"time\":\"" + LocalTime.now().withNano(0) + "\"}";
            reply(exchange, 200, json);
        });

        server.createContext("/echo", exchange -> {
            if (!"POST".equals(exchange.getRequestMethod())) {
                reply(exchange, 405, "{\"error\":\"POST only\"}");
                return;
            }
            String body = new String(exchange.getRequestBody().readAllBytes(), UTF_8);
            System.out.println("POST /echo " + body.strip());
            reply(exchange, 200, "{\"received\":" + body.strip() + "}");
        });

        server.start();
        System.out.println("http server on http://localhost:8090  (GET /time, POST /echo)");
    }

    private static void reply(com.sun.net.httpserver.HttpExchange exchange, int status, String json) throws IOException {
        byte[] bytes = json.getBytes(UTF_8);
        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream out = exchange.getResponseBody()) {
            out.write(bytes);
        }
    }
}
