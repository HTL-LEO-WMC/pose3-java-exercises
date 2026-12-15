package at.htlleonding.advanced;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/** Step: a listener list read by one thread and changed by another. ArrayList throws, CopyOnWriteArrayList does not. */
public class CopyOnWriteDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("ArrayList:            " + iterateWhileAdding(new ArrayList<>()));
        System.out.println("CopyOnWriteArrayList: " + iterateWhileAdding(new CopyOnWriteArrayList<>()));
    }

    static String iterateWhileAdding(List<String> listeners) throws InterruptedException {
        for (int i = 0; i < 1000; i++) {
            listeners.add("listener-" + i);
        }
        Thread writer = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                listeners.add("late-" + i);                 // registering while the reader iterates
            }
        }, "writer");

        String result;
        try {
            writer.start();
            int seen = 0;
            for (String listener : listeners) {             // the reader
                seen++;
                if (listener.isEmpty()) System.out.println();   // pretend to notify
            }
            result = "iterated " + seen + " listeners without an exception";
        } catch (java.util.ConcurrentModificationException e) {
            result = "ConcurrentModificationException after a concurrent add";
        }
        writer.join();
        return result;
    }
}
