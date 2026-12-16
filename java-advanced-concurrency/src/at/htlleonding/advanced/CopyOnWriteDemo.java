package at.htlleonding.advanced;

import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/** Step: a listener list, notified by one thread while another registers. The wrapper throws, copy-on-write does not. */
public class CopyOnWriteDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("synchronizedList:     " + notifyWhileRegistering(Collections.synchronizedList(new ArrayList<>())));
        System.out.println("CopyOnWriteArrayList: " + notifyWhileRegistering(new CopyOnWriteArrayList<>()));
    }

    static String notifyWhileRegistering(List<String> listeners) throws InterruptedException {
        for (int i = 0; i < 100; i++) {
            listeners.add("listener-" + i);
        }
        Thread registrar = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                listeners.add("late-" + i);                      // registers while the loop below runs
                Watchdog.sleepQuietly(5);
            }
        }, "registrar");
        registrar.start();

        int notified = 0;
        String result;
        try {
            for (String listener : listeners) {                  // the event thread notifies everybody
                Watchdog.sleepQuietly(1);                         // one millisecond per listener
                notified++;
            }
            result = "notified " + notified + ", no exception";
        } catch (ConcurrentModificationException e) {
            result = "ConcurrentModificationException after " + notified;
        }
        registrar.join();
        return result + ", list size now " + listeners.size();
    }
}
