package at.htlleonding.reflection;

/** The object the mini serializer turns into JSON. Only annotated fields are written. */
public class Person {

    @JsonField
    private String mName = "Ada";

    @JsonField(name = "age")
    private int mAge = 36;

    @JsonField(name = "admin")
    private boolean mAdmin = true;

    private String mPassword = "secret";
}
