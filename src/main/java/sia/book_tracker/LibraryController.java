package sia.book_tracker;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
public class LibraryController {
    private final BookRepository bookRepository;

    public LibraryController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping("/library")
    public String library(
        @RequestParam(name = "search", required = false) String search, 
        @RequestParam(name = "language", required = false) BookLanguage language,
        @RequestParam(name = "format", required = false) BookFormat format,
        @RequestParam(name = "read", required = false) Boolean read, 
        Model model) {
        
        // An empty string matches every book, so no special case is needed
        String searchText = (search == null) ? "" : search.trim();

        List<Book> books = bookRepository.filter(searchText, language, format, read);
        boolean isFilterActive = !searchText.isEmpty() || language != null || format != null || read != null;
        
        model.addAttribute("books", books); // Gets the list of all books and adds as a variable named "books"
        model.addAttribute("search", searchText);
        model.addAttribute("language", language);
        model.addAttribute("format", format);
        model.addAttribute("read", read);
        model.addAttribute("languages", BookLanguage.values());
        model.addAttribute("formats", BookFormat.values());
        model.addAttribute("filtersActive", isFilterActive);
        return "library";
    }
}
