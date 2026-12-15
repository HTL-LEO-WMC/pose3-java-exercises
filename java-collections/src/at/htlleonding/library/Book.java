package at.htlleonding.library;

// Step 2 adds equals, hashCode and Comparable. Until then two Books are never equal.
public class Book {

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
    public String toString() {
        return mTitle + " (" + mAuthor + ", " + mYear + ")";
    }
}
