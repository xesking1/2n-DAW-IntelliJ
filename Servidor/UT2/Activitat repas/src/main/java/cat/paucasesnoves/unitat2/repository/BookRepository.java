package cat.paucasesnoves.unitat2.repository;

import cat.paucasesnoves.unitat2.domain.entity.Book;
import cat.paucasesnoves.unitat2.domain.enums.Genre;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

/**
 * JpaRepository<Book, Long> ja proporciona findAll, findById, save, delete,
 * count, existsById i les variants amb Sort i Pageable.
 * Els mètodes següents afegeixen consultes específiques del nostre domini.
 */
// TODO B i C2: substitueix cada mètode default per la declaració de repositori.
// Conserva el nom, els paràmetres i el retorn; afegeix l’@Query quan pertoqui.
public interface BookRepository extends JpaRepository<Book, Long> {
    Book findByIsbn(String isbn);

    default List<Book> findByAuthor(String author) {
        throw new UnsupportedOperationException("TODO B: completa aquesta consulta");
    }

    default Page<Book> findByAuthor(String author, Pageable pageable) {
        throw new UnsupportedOperationException("TODO C2: completa aquesta consulta");
    }

    default List<Book> findByTitleContaining(String keyword) {
        throw new UnsupportedOperationException("TODO B: completa aquesta consulta");
    }

    List<Book> findByGenreOrderByPublishedDateDesc(Genre genre);

    @Query("SELECT b FROM Book b WHERE YEAR(b.publishedDate) = :year")
    List<Book> findBooksPublishedInYear(@Param("year") int year);

    default long countBooksByAuthorAndGenre(@Param("author") String author, @Param("genre") Genre genre) {
        throw new UnsupportedOperationException("TODO B: completa aquesta consulta");
    }

    default List<Book> searchTop5ByAuthor(@Param("name") String name) {
        throw new UnsupportedOperationException("TODO B: completa aquesta consulta");
    }
}
