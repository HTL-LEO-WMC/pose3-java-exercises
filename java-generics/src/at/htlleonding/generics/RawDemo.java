package at.htlleonding.generics;

import java.util.ArrayList;
import java.util.List;

// Step 1: the world before 2004. Compiles with a warning, crashes at runtime.
public class RawDemo {

    public static void main(String[] args) {
        List list = new ArrayList();          // raw type: a list of Object
        list.add("hello");
        list.add(42);                         // nobody objects

        String first = (String) list.get(0);  // cast, because the compiler only knows Object
        System.out.println(first.toUpperCase());
        String second = (String) list.get(1); // compiles, crashes here
        System.out.println(second.toUpperCase());
    }
}
