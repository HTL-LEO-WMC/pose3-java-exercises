package at.htlleonding.net;

import java.io.Serializable;
import java.time.LocalDateTime;

/** Both sides need this exact class on their classpath. */
public record Message(String sender, String text, LocalDateTime sentAt) implements Serializable {
}
