package sia.book_tracker;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final BookRepository bookRepository;

    public DataLoader(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        if (bookRepository.count() == 0) {
            Book book = new Book("Dune", "Frank Herbert",
                    BookLanguage.ENGLISH, BookFormat.NOVEL, false, false);
            bookRepository.save(book);
        }

        for (Book b : bookRepository.findAll()) {
            System.out.println("Found book: " + b.getTitle() + " by " + b.getAuthor());
        }
    }
}