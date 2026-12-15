package at.htlleonding.greeting;

import com.google.gson.Gson;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/** The greeting word and the default name, read from greeting.json on the classpath. */
public record GreetingConfig(String greeting, String defaultName) {

    public static GreetingConfig load() {
        InputStream in = GreetingConfig.class.getResourceAsStream("/greeting.json");
        if (in == null) {
            throw new IllegalStateException("greeting.json is missing from the classpath");
        }
        try (Reader reader = new InputStreamReader(in, StandardCharsets.UTF_8)) {
            return new Gson().fromJson(reader, GreetingConfig.class);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
