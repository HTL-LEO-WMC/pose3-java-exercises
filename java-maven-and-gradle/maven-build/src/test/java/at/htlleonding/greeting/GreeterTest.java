package at.htlleonding.greeting;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreeterTest {

    @Test
    void greetsByName() {
        Greeter greeter = new Greeter("Hello");

        String result = greeter.greet("Ada");

        assertEquals("Hello, Ada!", result);
    }

    @Test
    void loadsConfigFromClasspath() {
        GreetingConfig config = GreetingConfig.load();

        assertEquals("Servus", config.greeting());
        assertEquals("Ada", config.defaultName());
    }
}
