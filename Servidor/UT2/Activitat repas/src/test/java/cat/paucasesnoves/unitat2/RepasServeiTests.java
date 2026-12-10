package cat.paucasesnoves.unitat2;

import cat.paucasesnoves.unitat2.domain.entity.Book;
import cat.paucasesnoves.unitat2.domain.enums.Genre;
import cat.paucasesnoves.unitat2.repository.BookRepository;
import cat.paucasesnoves.unitat2.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import static org.assertj.core.api.Assertions.*;

/** Comprovacions del professor: cal completar el servei, a més del repositori. */
@SpringBootTest
@Transactional
class RepasServeiTests {
    @Autowired BookService service;
    @Autowired BookRepository books;

    @Test void serveiCreaActualitzaIElimina() {
        Book input = new Book("Repàs", "Autora de prova", "0000000000888",
                LocalDate.of(2026, 11, 11), Genre.SCIENCE);
        input.setId(1L); // El servei ha d'ignorar l'ID rebut en una creació.
        Book created = service.create(input);
        assertThat(created.getId()).isNotNull().isNotEqualTo(1L);
        assertThat(books.count()).isEqualTo(22);
        assertThat(books.findById(1L).orElseThrow().getTitle()).isEqualTo("Clean Code");
        Book changes = new Book("Repàs revisat", "Autora revisada", "0000000000889",
                LocalDate.of(2025, 1, 2), Genre.ESSAY);
        Book updated = service.update(created.getId(), changes);
        assertThat(updated.getId()).isEqualTo(created.getId());
        assertThat(updated.getTitle()).isEqualTo(changes.getTitle());
        assertThat(updated.getAuthor()).isEqualTo(changes.getAuthor());
        assertThat(updated.getIsbn()).isEqualTo(changes.getIsbn());
        assertThat(updated.getPublishedDate()).isEqualTo(changes.getPublishedDate());
        assertThat(updated.getGenre()).isEqualTo(changes.getGenre());
        service.delete(created.getId());
        assertThat(books.findById(created.getId())).isEmpty();
        assertThat(books.count()).isEqualTo(21);
    }

    @Test void actualitzarAbsentNoCreaLlibre() {
        Book changes = new Book("Absent", "Autora", "0000000000890", null, Genre.NOVEL);
        assertThat(service.update(9999L, changes)).isNull();
        assertThat(books.count()).isEqualTo(21);
    }

    @Test void serveiRetornaElContingutDeLaPagina() {
        assertThat(service.getPageByAuthor("Robert C. Martin", 0, 2))
                .extracting(Book::getTitle).containsExactly("Clean Code", "Clean Architecture");
        assertThat(service.getPageByAuthor("Robert C. Martin", 1, 2))
                .extracting(Book::getTitle).containsExactly("Agile Software Development");
        assertThat(service.getPageByAuthor("Robert C. Martin", 2, 2)).isEmpty();
    }
}
