package sia.book_tracker;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository bookRepository;
    
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    public List<Book> filter(String search, BookLanguage language, BookFormat format, Boolean read) {
        // An empty string matches every book, so no special case is needed
        String searchText = (search == null) ? "" : search.trim();
        return bookRepository.filter(searchText, language, format, read);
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
    private String convertBlankToNull(String text) {
        return (text == null || text.isBlank()) ? null : text.trim();
    }
    private void cleanUp(Book book) {
        book.setSeriesName(convertBlankToNull(book.getSeriesName()));
        book.setCoverUrl(convertBlankToNull(book.getCoverUrl()));
        book.setNotes(convertBlankToNull(book.getNotes()));
    }
}