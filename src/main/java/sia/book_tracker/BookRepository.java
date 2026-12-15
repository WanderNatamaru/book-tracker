package sia.book_tracker;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("""
        SELECT b FROM Book b
        WHERE (LOWER(b.title) LIKE LOWER(CONCAT('%', :search, '%'))
               OR LOWER(b.author) LIKE LOWER(CONCAT('%', :search, '%'))
               OR LOWER(b.seriesName) LIKE LOWER(CONCAT('%', :search, '%')))
          AND (:language IS NULL OR b.language = :language)
          AND (:format IS NULL OR b.format = :format)
          AND (:read IS NULL OR b.isRead = :read)
        """)
        List<Book> filter(@Param("search") String search,
                @Param("language") BookLanguage language,
                @Param("format") BookFormat format,
                @Param("read") Boolean read);
}