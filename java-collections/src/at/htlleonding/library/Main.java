package at.htlleonding.library;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class Main {

    public static void main(String[] args) {
        System.out.println("Library ready");
        step1Lists();
        step2Equality();
        step3Sets();
        step4Queues();
        step5Maps();
        step6Iterating();
        step7Utilities();
    }

    static void step1Lists() {
        System.out.println("\n== Step 1: List ==");
        List<Book> shelf = new ArrayList<>(Catalog.sampleBooks());
        System.out.println(shelf.size() + " books, first: " + shelf.get(0));
        shelf.add(0, new Book("978-0-00-000000-1", "Zero", "Nobody", 2000, Genre.CHILDREN));
        shelf.set(1, new Book("978-0-14-143951-8", "Pride and Prejudice (annotated)", "Jane Austen", 1813, Genre.NOVEL));
        System.out.println("after insert and replace: " + shelf.get(0) + " | " + shelf.get(1));
        shelf.remove(0);
        System.out.println("index of Sapiens: " + indexOfTitle(shelf, "Sapiens"));
        System.out.println("contains Emma? " + shelf.contains(new Book("978-0-14-143960-0", "", "", 0, Genre.NOVEL)));
        System.out.println("first: " + shelf.getFirst() + ", last: " + shelf.getLast());

        List<Integer> numbers = new ArrayList<>(List.of(10, 20, 30));
        numbers.remove(1);                                  // by INDEX: removes 20
        numbers.remove(Integer.valueOf(10));                // by VALUE: removes 10
        System.out.println("remove trap: " + numbers);
    }

    static int indexOfTitle(List<Book> books, String title) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getTitle().equals(title)) {
                return i;
            }
        }
        return -1;
    }

    static void step2Equality() {
        System.out.println("\n== Step 2: equals and hashCode ==");
        Book a = new Book("978-0-06-231609-7", "Sapiens", "Yuval Noah Harari", 2011, Genre.HISTORY);
        Book b = new Book("978-0-06-231609-7", "Sapiens", "Yuval Noah Harari", 2011, Genre.HISTORY);
        System.out.println("a == b: " + (a == b));
        System.out.println("a.equals(b): " + a.equals(b));
        System.out.println("same hashCode: " + (a.hashCode() == b.hashCode()));

        Set<Book> set = new HashSet<>();
        set.add(a);
        set.add(b);
        System.out.println("HashSet size: " + set.size());
        System.out.println("contains a fresh copy: " + set.contains(
                new Book("978-0-06-231609-7", "Sapiens", "Yuval Noah Harari", 2011, Genre.HISTORY)));

        Isbn one = new Isbn("978-0-06-231609-7");
        Isbn two = new Isbn("978-0-06-231609-7");
        System.out.println("record equals: " + one.equals(two) + ", " + one);
    }

    static void step3Sets() {
        System.out.println("\n== Step 3: Set ==");
        List<Book> books = Catalog.sampleBooks();
        Set<String> authors = new HashSet<>();
        for (Book book : books) {
            authors.add(book.getAuthor());
        }
        System.out.println("distinct authors: " + authors.size());

        Set<String> inOrder = new LinkedHashSet<>();
        for (Book book : books) {
            inOrder.add(book.getAuthor());
        }
        System.out.println("insertion order: " + inOrder);

        Set<Book> byTitle = new TreeSet<>(books);            // natural order: compareTo
        System.out.println("by title: " + byTitle);

        Set<Book> byYear = new TreeSet<>(Comparator.comparingInt(Book::getYear));
        byYear.addAll(books);
        System.out.println("by year: " + byYear);

        Set<Genre> fiction = EnumSet.of(Genre.NOVEL, Genre.COMIC, Genre.CHILDREN);
        Set<Genre> nonFiction = EnumSet.complementOf(EnumSet.copyOf(fiction));
        System.out.println("fiction: " + fiction + ", non-fiction: " + nonFiction);
    }

    static void step4Queues() {
        System.out.println("\n== Step 4: Queue, stack, priority queue ==");
        Queue<String> waitingList = new ArrayDeque<>();
        waitingList.offer("Ada");
        waitingList.offer("Grace");
        waitingList.offer("Linus");
        System.out.println("next in line: " + waitingList.peek());
        System.out.println("served: " + waitingList.poll() + ", then " + waitingList.poll());
        System.out.println("left: " + waitingList + ", poll on empty later gives: " + new ArrayDeque<String>().poll());

        Deque<String> undo = new ArrayDeque<>();
        undo.push("lend Sapiens");
        undo.push("return Emma");
        undo.push("lend Tintin");
        System.out.println("undo: " + undo.pop() + ", then " + undo.pop() + ", top now: " + undo.peek());

        Queue<Book> oldestFirst = new PriorityQueue<>(Comparator.comparingInt(Book::getYear));
        oldestFirst.addAll(Catalog.sampleBooks());
        System.out.println("printed heap: " + oldestFirst.size() + " books, head: " + oldestFirst.peek());
        StringBuilder order = new StringBuilder();
        while (!oldestFirst.isEmpty()) {
            order.append(oldestFirst.poll().getYear()).append(' ');
        }
        System.out.println("polled: " + order.toString().trim());
    }

    static void step5Maps() {
        System.out.println("\n== Step 5: Map ==");
        Map<String, Book> byIsbn = new HashMap<>();
        for (Book book : Catalog.sampleBooks()) {
            byIsbn.put(book.getIsbn(), book);
        }
        System.out.println("lookup: " + byIsbn.get("978-0-06-231609-7"));
        System.out.println("missing: " + byIsbn.get("000"));
        System.out.println("containsKey: " + byIsbn.containsKey("978-0-14-143960-0"));

        Map<String, Integer> loans = new HashMap<>();
        for (String isbn : List.of("978-0-06-231609-7", "978-0-14-143960-0", "978-0-06-231609-7")) {
            loans.merge(isbn, 1, Integer::sum);
        }
        System.out.println("loans of Sapiens: " + loans.get("978-0-06-231609-7")
                + ", of Tintin: " + loans.getOrDefault("978-1-4197-4183-9", 0));

        Map<Genre, List<Book>> byGenre = new EnumMap<>(Genre.class);
        for (Book book : Catalog.sampleBooks()) {
            byGenre.computeIfAbsent(book.getGenre(), g -> new ArrayList<>()).add(book);
        }
        for (Map.Entry<Genre, List<Book>> entry : byGenre.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue().size());
        }

        Map<String, Integer> firstSeen = new LinkedHashMap<>();
        Map<String, Integer> sorted = new TreeMap<>();
        for (Book book : Catalog.sampleBooks()) {
            firstSeen.merge(book.getAuthor(), 1, Integer::sum);
            sorted.merge(book.getAuthor(), 1, Integer::sum);
        }
        System.out.println("LinkedHashMap: " + firstSeen.keySet());
        System.out.println("TreeMap:       " + sorted.keySet());
    }

    static void step6Iterating() {
        System.out.println("\n== Step 6: iterating and ConcurrentModificationException ==");
        List<Book> books = new ArrayList<>(Catalog.sampleBooks());
        try {
            for (Book book : books) {
                if (book.getGenre() == Genre.NOVEL) {
                    books.remove(book);                     // modifies the list inside for-each
                }
            }
        } catch (java.util.ConcurrentModificationException e) {
            System.out.println("caught: " + e.getClass().getSimpleName());
        }

        List<Book> viaIterator = new ArrayList<>(Catalog.sampleBooks());
        Iterator<Book> it = viaIterator.iterator();
        while (it.hasNext()) {
            if (it.next().getGenre() == Genre.NOVEL) {
                it.remove();                                // 1: through the iterator
            }
        }
        System.out.println("iterator.remove: " + viaIterator.size());

        List<Book> viaRemoveIf = new ArrayList<>(Catalog.sampleBooks());
        viaRemoveIf.removeIf(book -> book.getGenre() == Genre.NOVEL);   // 2: removeIf
        System.out.println("removeIf:        " + viaRemoveIf.size());

        List<Book> viaCopy = new ArrayList<>(Catalog.sampleBooks());
        for (Book book : new ArrayList<>(viaCopy)) {        // 3: iterate a copy
            if (book.getGenre() == Genre.NOVEL) {
                viaCopy.remove(book);
            }
        }
        System.out.println("copy:            " + viaCopy.size());
    }

    static void step7Utilities() {
        System.out.println("\n== Step 7: utilities and immutable collections ==");
        String[] codes = { "en", "de", "fr" };
        List<String> view = Arrays.asList(codes);
        view.set(0, "EN");
        System.out.println("asList writes through: " + codes[0]);
        try {
            view.add("es");
        } catch (UnsupportedOperationException e) {
            System.out.println("asList.add: " + e.getClass().getSimpleName());
        }

        List<String> immutable = List.of("en", "de", "fr");
        try {
            immutable.set(0, "EN");
        } catch (UnsupportedOperationException e) {
            System.out.println("List.of.set: " + e.getClass().getSimpleName());
        }

        List<String> growable = new ArrayList<>(Arrays.asList(codes));
        growable.add("es");
        String[] back = growable.toArray(new String[0]);
        System.out.println("growable: " + growable + ", array length: " + back.length);

        List<Book> books = new ArrayList<>(Catalog.sampleBooks());
        Collections.sort(books);
        System.out.println("sorted first: " + books.getFirst());
        books.sort(Comparator.comparing(Book::getAuthor).thenComparingInt(Book::getYear).reversed());
        System.out.println("by author desc, first: " + books.getFirst());
        System.out.println("reversed view first: " + books.reversed().getFirst());
        Collections.shuffle(books, new java.util.Random(42));
        System.out.println("max by year: " + Collections.max(books, Comparator.comparingInt(Book::getYear)));

        List<Book> snapshot = List.copyOf(books);
        books.clear();
        System.out.println("original cleared: " + books.size() + ", snapshot keeps: " + snapshot.size());
    }
}
