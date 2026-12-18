package sia.book_tracker;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

@Service
public class StatsService {
    private final BookRepository bookRepository;

    public StatsService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> findAllBooks() {
        return bookRepository.findAll();
    }

    public Map<BookLanguage, Long> groupByLanguage() {
        List<Book> books = findAllBooks();
        return books.stream().filter(b -> b.getLanguage() != null).collect(Collectors.groupingBy(Book::getLanguage, TreeMap::new, Collectors.counting()));
    }

    public Map<BookFormat, Long> groupByFormat() {
        List<Book> books = findAllBooks();
        return books.stream().filter(b -> b.getFormat() != null).collect(Collectors.groupingBy(Book::getFormat, TreeMap::new, Collectors.counting()));
    }

    public Map<String, Long> groupByAuthor() {
        List<Book> books = findAllBooks();
        return books.stream().filter(b -> b.getAuthor() != null).collect(Collectors.groupingBy(Book::getAuthor, TreeMap::new, Collectors.counting()));
    }
}
