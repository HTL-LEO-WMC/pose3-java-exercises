package at.htlleonding.library;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// The optional extensions. Not called from Main, so the main output stays as on the slides.
public class Extensions {

    static void extension1Timing() {
        List<Integer> array = new ArrayList<>();
        List<Integer> linked = new LinkedList<>();
        for (List<Integer> list : List.of(array, linked)) {
            long start = System.nanoTime();
            for (int i = 0; i < 100_000; i++) {
                list.add(0, i);                            // insert at the FRONT
            }
            long inserted = System.nanoTime();
            long sum = 0;
            for (int i = 0; i < list.size(); i += 1_000) {
                sum += list.get(i);                        // random access
            }
            long done = System.nanoTime();
            System.out.printf("%-10s insert %5d ms, get %5d ms%n",
                    list.getClass().getSimpleName(), (inserted - start) / 1_000_000, (done - inserted) / 1_000_000);
        }
    }

    // Extension 2: a catalogue you can for-each over
    public static class IterableCatalog implements Iterable<Book> {
        private final List<Book> mBooks = Catalog.sampleBooks();

        @Override
        public Iterator<Book> iterator() {
            return mBooks.iterator();
        }
    }

    public static void main(String[] args) {
        extension1Timing();
        for (Book book : new IterableCatalog()) {           // for-each over your own class
            System.out.println(book);
        }
    }
}
