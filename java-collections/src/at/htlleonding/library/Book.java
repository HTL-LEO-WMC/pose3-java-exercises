package at.htlleonding.library;

import java.util.Objects;

public class Book implements Comparable<Book> {

    private final String mIsbn;
    private final String mTitle;
    private final String mAuthor;
    private final int mYear;
    private final Genre mGenre;

    public Book(String isbn, String title, String author, int year, Genre genre) {
        mIsbn = isbn;
        mTitle = title;
        mAuthor = author;
        mYear = year;
        mGenre = genre;
    }

    public String getIsbn() { return mIsbn; }
    public String getTitle() { return mTitle; }
    public String getAuthor() { return mAuthor; }
    public int getYear() { return mYear; }
    public Genre getGenre() { return mGenre; }

    @Override
    public int compareTo(Book other) {              // natural order: by title
        return mTitle.compareTo(other.mTitle);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(mIsbn, book.mIsbn);   // two books are equal when the ISBN is
    }

    @Override
    public int hashCode() {
        return Objects.hash(mIsbn);                 // the SAME field as equals
    }

    @Override
    public String toString() {
        return mTitle + " (" + mAuthor + ", " + mYear + ")";
    }
}
