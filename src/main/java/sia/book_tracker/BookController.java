package sia.book_tracker;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

// FIXME: The date isn't saving on books

@Controller
@RequestMapping("/books")
public class BookController {
    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("books", bookRepository.findAll());
        model.addAttribute("book", new Book());
        model.addAttribute("languages", BookLanguage.values());
        model.addAttribute("formats", BookFormat.values());
        return "add-book";
    }

    @PostMapping
    public String saveBook(@ModelAttribute("book") Book book) {
        // Convert blank boxes to null
        cleanUp(book);
        bookRepository.save(book);
        return "redirect:/library";
    }

    // Shows the edit form
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Book book = bookRepository.findById(id).orElse(null);
        if (book == null) {
            return "redirect:/library";
        }
        model.addAttribute("book", book);
        model.addAttribute("languages", BookLanguage.values());
        model.addAttribute("formats", BookFormat.values());
        return "add-book";
    }

    @PostMapping("/{id}")
    public String updateBook(@PathVariable Long id, Model model, @ModelAttribute("book") Book book) {
        book.setId(id);
        cleanUp(book);
        bookRepository.save(book);
        return "redirect:/library";
    }

    @PostMapping("/{id}/delete")   // example: becomes /books/5/delete
    public String deleteBook(@PathVariable Long id) {
        bookRepository.deleteById(id);
        return "redirect:/library";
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
