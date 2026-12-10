package cat.paucasesnovescifp.unitat2_2627.repository;

import cat.paucasesnovescifp.unitat2_2627.domain.entity.Book;
import cat.paucasesnovescifp.unitat2_2627.domain.enums.Genre;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


/*
* JPARepository<Book, Long> ja proporciona, findAll (select * from BOOK),
* findById, save, delete, count, existsById, i les variants de Sort, Pageable.
* Els mètodes següents afeigeixen consultes específiques del nostre domini
 */
public interface BookRepository extends JpaRepository<Book, Long> {
    // Cerca per una columna única: SQL equivalent a where isbn = ?
    Book findByIsbn(String isbn);

    // Autor exacte (no és un LIKE) : retorna els seus llibres
    List<Book> findByAuthor(String author);

    //Ampliació: Page conté els resultats i les metadades de paginació
    Page<Book> findByAuthor(String author, Pageable pageable);

    //Containing prepara la consulta amb el LIKE
    List<Book> findByTitleContaining(String keyword);

    List<Book> findByGenreOrderByPublishedDateDesc(Genre genre);

    //JPQL Java Persistence Query Language.
    @Query("SELECT b FROM Book b WHERE YEAR(b.publishedDate) = :year")
    List<Book> findBooksPublishedInYear(@Param("year") int year);

    @Query("SELECT COUNT(b) FROM Book b WHERE b.author = :author AND b.genre = :genre")
    long countBooksByAuthorAndGenre(@Param("author") String author,
                                    @Param("genre") Genre genre);

    //SQL Natiu
    @Query(value = "SELECT * FROM Book where author LIKE CONCAT('%',:name,'%') ORDER BY id LIMIT 5",
     nativeQuery = true)
    List<Book> searchTop5ByAuthor(@Param("name") String name);

}
