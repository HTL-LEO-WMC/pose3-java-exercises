package at.htlleonding.net;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class HttpTool {

    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build();                                             // one per application

    public static void main(String[] args) throws IOException, InterruptedException {
        String mode = args.length > 0 ? args[0] : "get";
        switch (mode) {
            case "get" -> get(args.length > 1 ? args[1] : "https://api.github.com/repos/openjdk/jdk");
            case "post" -> post(args.length > 1 ? args[1] : "http://localhost:8090/echo");
            case "async" -> async();
            default -> System.out.println("usage: HttpTool get|post|async [url]");
        }
    }

    static void get(String url) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();

        HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("status:       " + response.statusCode());
        System.out.println("content-type: " + response.headers().firstValue("content-type").orElse("?"));
        System.out.println("http version: " + response.version());
        String body = response.body();
        System.out.println("body:         " + body.substring(0, Math.min(200, body.length())) + " ...");
    }

    static void post(String url) throws IOException, InterruptedException {
        String json = """
                {"name": "Ada", "age": 36}
                """;
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() / 100 != 2) {                    // a non-2xx is NOT an exception
            throw new IOException("server answered " + response.statusCode());
        }
        System.out.println("status: " + response.statusCode());
        System.out.println("body:   " + response.body());
    }

    static void async() {
        List<URI> uris = List.of(
                URI.create("https://api.github.com/repos/openjdk/jdk"),
                URI.create("https://api.github.com/repos/junit-team/junit-framework"),
                URI.create("https://api.github.com/repos/apache/maven"));

        long start = System.nanoTime();
        List<CompletableFuture<String>> futures = uris.stream()
                .map(uri -> CLIENT.sendAsync(HttpRequest.newBuilder(uri).build(),
                                HttpResponse.BodyHandlers.ofString())
                        .thenApply(response -> uri.getPath() + " -> " + response.statusCode()
                                + ", " + response.body().length() + " chars"))
                .toList();

        CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new)).join();   // wait for all three
        futures.forEach(future -> System.out.println(future.join()));
        System.out.printf("three requests in %d ms%n", (System.nanoTime() - start) / 1_000_000);
    }
}
