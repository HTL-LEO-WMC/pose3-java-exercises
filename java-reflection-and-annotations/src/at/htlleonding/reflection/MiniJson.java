package at.htlleonding.reflection;

import java.lang.reflect.Field;
import java.util.StringJoiner;

/** Step 8: a serializer that writes every @JsonField of any object it is given. */
public class MiniJson {

    public static void main(String[] args) throws IllegalAccessException {
        System.out.println(toJson(new Person()));
        System.out.println(toJson(new Calculator()));
    }

    static String toJson(Object obj) throws IllegalAccessException {
        StringJoiner json = new StringJoiner(", ", "{", "}");
        for (Field f : obj.getClass().getDeclaredFields()) {
            JsonField mark = f.getAnnotation(JsonField.class);
            if (mark == null) {
                continue;
            }
            f.setAccessible(true);
            String key = mark.name().isEmpty() ? f.getName() : mark.name();
            json.add("\"" + key + "\": " + literal(f.get(obj)));
        }
        return json.toString();
    }

    /** Numbers and booleans without quotes, null as null, everything else as a quoted string. */
    static String literal(Object value) {
        if (value == null) {
            return "null";
        }
        if (value instanceof Number || value instanceof Boolean) {
            return value.toString();
        }
        return "\"" + value + "\"";
    }
}
