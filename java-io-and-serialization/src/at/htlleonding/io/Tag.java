package at.htlleonding.io;

import java.io.Serializable;

/** A record: serialized by its components, rebuilt through the canonical constructor. */
public record Tag(String name) implements Serializable {

    public Tag {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("tag name must not be blank");
        }
    }
}
