package at.htlleonding.library;

import java.util.ArrayList;
import java.util.List;

public class Catalog {

    public static List<Book> sampleBooks() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("978-0-14-143951-8", "Pride and Prejudice", "Jane Austen", 1813, Genre.NOVEL));
        books.add(new Book("978-0-553-38016-3", "A Brief History of Time", "Stephen Hawking", 1988, Genre.SCIENCE));
        books.add(new Book("978-0-06-231609-7", "Sapiens", "Yuval Noah Harari", 2011, Genre.HISTORY));
        books.add(new Book("978-1-4197-4183-9", "Tintin in Tibet", "Herge", 1960, Genre.COMIC));
        books.add(new Book("978-0-14-143960-0", "Emma", "Jane Austen", 1815, Genre.NOVEL));
        books.add(new Book("978-0-14-118776-1", "The Selfish Gene", "Richard Dawkins", 1976, Genre.SCIENCE));
        return books;
    }
}
