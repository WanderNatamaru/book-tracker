package sia.book_tracker;

import java.util.Comparator;

// A comparator class to allow sorting by title alphabetically
public class SortByTitle implements Comparator<Book> {
    @Override
    public int compare(Book a, Book b) {
        return a.getTitle().compareTo(b.getTitle());
    }
}
