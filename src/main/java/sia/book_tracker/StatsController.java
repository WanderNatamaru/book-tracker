package sia.book_tracker;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class StatsController {
    private final StatsService statsService;

    public StatsController(StatsService statsService) {
        this.statsService = statsService;
    }

    @GetMapping("/stats")
    public String stats(Model model) {
        List<Book> books = statsService.findAllBooks();

        // Calculate statistics
        int totalBooks = books.size();
        long readCount = books.stream().filter(Book::isRead).count();
        long unreadCount = totalBooks - readCount;
        long soiledCount = books.stream().filter(Book::isSoiled).count();
        int percentRead = (totalBooks <= 0) ? 0 : (int) Math.round(readCount * 100 / totalBooks);

        model.addAttribute("totalBooks", totalBooks);
        model.addAttribute("readCount", readCount);
        model.addAttribute("unreadCount", unreadCount);
        model.addAttribute("soiledCount", soiledCount);
        model.addAttribute("percentRead", percentRead);
        model.addAttribute("byLanguage", statsService.groupByLanguage());
        model.addAttribute("byFormat", statsService.groupByFormat());
        model.addAttribute("byAuthor", statsService.groupByAuthor());
        return "stats";
    }
    
}
