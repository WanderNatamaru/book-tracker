package sia.book_tracker;

import org.springframework.stereotype.Service;
import java.util.LinkedHashMap;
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
        return sortLanguagesDescending(books.stream().filter(b -> b.getLanguage() != null).collect(Collectors.groupingBy(Book::getLanguage, TreeMap::new, Collectors.counting())));
    }

    public Map<BookFormat, Long> groupByFormat() {
        List<Book> books = findAllBooks();
        return sortFormatsDescending(books.stream().filter(b -> b.getFormat() != null).collect(Collectors.groupingBy(Book::getFormat, TreeMap::new, Collectors.counting())));
    }

    public Map<String, Long> groupByAuthor() {
        List<Book> books = findAllBooks();
        return sortAuthorsDescending(books.stream().filter(b -> b.getAuthor() != null).collect(Collectors.groupingBy(Book::getAuthor, TreeMap::new, Collectors.counting())));
    }

    // Helper functions
    private Map<String, Long> sortAuthorsDescending(Map<String, Long> map) {
        Map<String, Long> sortedMap = map.entrySet()
            .stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (a, b) -> a,
                LinkedHashMap::new
            ));
        return sortedMap;
    }
    private Map<BookLanguage, Long> sortLanguagesDescending(Map<BookLanguage, Long> map) {
        Map<BookLanguage, Long> sortedMap = map.entrySet()
            .stream()
            .sorted(Map.Entry.<BookLanguage, Long>comparingByValue().reversed())
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (a, b) -> a,
                LinkedHashMap::new
            ));
        return sortedMap;
    }
    private Map<BookFormat, Long> sortFormatsDescending(Map<BookFormat, Long> map) {
        Map<BookFormat, Long> sortedMap = map.entrySet()
            .stream()
            .sorted(Map.Entry.<BookFormat, Long>comparingByValue().reversed())
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (a, b) -> a,
                LinkedHashMap::new
            ));
        return sortedMap;
    }

}
