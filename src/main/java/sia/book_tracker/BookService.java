package sia.book_tracker;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Collections;

@Service
public class BookService {
    private final BookRepository bookRepository;
    
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> findAll() {
        return sortByTitle(bookRepository.findAll());
    }

    public List<Book> filter(String search, BookLanguage language, BookFormat format, Boolean read) {
        // An empty string matches every book, so no special case is needed
        String searchText = (search == null) ? "" : search.trim();
        List<Book> books = bookRepository.filter(searchText, language, format, read);
        return sortByTitle(books);
    }

    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    public Boolean existsById(Long id) {
        return bookRepository.existsById(id);
    }

    public Book add(Book book) {
        // Convert blank boxes to null
        cleanUp(book);
        return bookRepository.save(book);
    }

    public Book update(Long id, Book book) {
        book.setId(id);
        cleanUp(book);
        return bookRepository.save(book);
    }

    public void delete(Long id) {
        bookRepository.deleteById(id);
    }

    // Helper Functions
    // ↓ So that all queries will be sorted alphabetically by default ↓
    private List<Book> sortByTitle(List<Book> books) { 
        Collections.sort(books, new SortByTitle());
        return books;
    }
    private String convertBlankToNull(String text) {
        return (text == null || text.isBlank()) ? null : text.trim();
    }
    private void cleanUp(Book book) {
        book.setSeriesName(convertBlankToNull(book.getSeriesName()));
        book.setCoverUrl(convertBlankToNull(book.getCoverUrl()));
        book.setNotes(convertBlankToNull(book.getNotes()));
    }
}