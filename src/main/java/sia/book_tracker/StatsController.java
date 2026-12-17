package sia.book_tracker;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

// import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class StatsController {
    private final BookRepository bookRepository;

    public StatsController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping("/stats")
    public String stats(Model model) {
        List<Book> books = bookRepository.findAll();

        // Calculate statistics
        int totalBooks = books.size();
        long readCount = books.stream().filter(Book::isRead).count();
        long unreadCount = totalBooks - readCount;
        long soiledCount = books.stream().filter(Book::isSoiled).count();
        int percentRead = (totalBooks <= 0) ? 0 : (int) Math.round(readCount * 100 / totalBooks);

        // Group books by language
        Map<BookLanguage, Long> byLanguage = books.stream().filter(b -> b.getLanguage() != null).collect(Collectors.groupingBy(Book::getLanguage, TreeMap::new, Collectors.counting()));

        // Group books by format
        Map<BookFormat, Long> byFormat = books.stream().filter(b -> b.getFormat() != null).collect(Collectors.groupingBy(Book::getFormat, TreeMap::new, Collectors.counting()));

        // Group books by author
        Map<String, Long> byAuthor = books.stream().filter(b -> b.getAuthor() != null).collect(Collectors.groupingBy(Book::getAuthor, TreeMap::new, Collectors.counting()));

        model.addAttribute("totalBooks", totalBooks);
        model.addAttribute("readCount", readCount);
        model.addAttribute("unreadCount", unreadCount);
        model.addAttribute("soiledCount", soiledCount);
        model.addAttribute("percentRead", percentRead);
        model.addAttribute("byLanguage", byLanguage);
        model.addAttribute("byFormat", byFormat);
        model.addAttribute("byAuthor", byAuthor);
        return "stats";
    }
    
}
