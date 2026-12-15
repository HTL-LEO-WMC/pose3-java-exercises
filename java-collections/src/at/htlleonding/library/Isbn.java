package at.htlleonding.library;

// A record: equals, hashCode and toString by content, for free.
public record Isbn(String value) {

    public Isbn {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("ISBN must not be blank");
        }
    }
}
