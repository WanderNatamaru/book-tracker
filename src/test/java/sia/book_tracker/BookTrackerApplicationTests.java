package sia.book_tracker;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:book-repository-tests")
class BookRepositoryTests {

    @Autowired
    private BookRepository bookRepository;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        bookRepository.saveAll(List.of(
                new Book("The Hobbit", "J.R.R. Tolkien", BookLanguage.ENGLISH,
                        BookFormat.NOVEL, false, false),
                new Book("The Fellowship", "J.R.R. Tolkien", BookLanguage.ENGLISH,
                        BookFormat.NOVEL, true, false, "Middle-earth", 1, null, null, null),
                new Book("Another Story", "A. Writer", BookLanguage.SPANISH,
                        BookFormat.NOVEL, false, false)));
        bookRepository.flush();
    }

    @Test
    void filterSearchMatchesTitleAuthorAndSeriesWithoutNullSeriesHidingMatches() {
        assertThat(bookRepository.filter("HOBBIT", null, null, null))
                .extracting(Book::getTitle)
                .containsExactly("The Hobbit");
        assertThat(bookRepository.filter("tolkien", null, null, null))
                .extracting(Book::getTitle)
                .containsExactlyInAnyOrder("The Hobbit", "The Fellowship");
        assertThat(bookRepository.filter("middle-earth", null, null, null))
                .extracting(Book::getTitle)
                .containsExactly("The Fellowship");
    }

    @Test
    void filterCanSelectUnreadBooksWhenReadIsFalse() {
        assertThat(bookRepository.filter("", null, null, false))
                .extracting(Book::getTitle)
                .containsExactlyInAnyOrder("The Hobbit", "Another Story");
    }
}
