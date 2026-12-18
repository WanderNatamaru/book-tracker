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
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("book", new Book());
        model.addAttribute("languages", BookLanguage.values());
        model.addAttribute("formats", BookFormat.values());
        return "add-book";
    }

    // Adding a book to the database
    @PostMapping
    public String saveBook(@ModelAttribute("book") Book book) {
        bookService.add(book);
        return "redirect:/library";
    }

    // Shows the edit form
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id).orElse(null);
        if (book == null) {
            return "redirect:/library";
        }
        model.addAttribute("book", book);
        model.addAttribute("languages", BookLanguage.values());
        model.addAttribute("formats", BookFormat.values());
        return "add-book";
    }

    // Updating a book
    @PostMapping("/{id}")
    public String updateBook(@PathVariable Long id, Model model, @ModelAttribute("book") Book book) {
        if (bookService.existsById(id)) {
            bookService.update(id, book);
        }
        return "redirect:/library";
    }

    @PostMapping("/{id}/delete")   // example: becomes /books/5/delete
    public String deleteBook(@PathVariable Long id) {
        bookService.delete(id);
        return "redirect:/library";
    }
}
