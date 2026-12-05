package cat.paucasesnovescifp.unitat2_2627.service;

import cat.paucasesnovescifp.unitat2_2627.domain.entity.Book;
import cat.paucasesnovescifp.unitat2_2627.domain.enums.Genre;
import cat.paucasesnovescifp.unitat2_2627.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class BookService {
    private final BookRepository repo;
    private final Random random = new Random(); //posarem preus aleatoris

    @Autowired
    public BookService(BookRepository repo){
        this.repo = repo;
    }

    //CRUD: Els mètodes de BookRepository gestionen l'accés a la BBDD
    public List<Book> getAll(){
        return addSimulatedPrices(repo.findAll());
    }

    public Book getById(Long id){
        return repo.findById(id)
                .map(this::addSimulatedPrice)
                .orElse(null);
    }

    public Book create(Book book){
        book.setId(null);
        return repo.save(book);
    }

    public Book update(Long id, Book book){
        return repo.findById(id).map(existing -> {
                    existing.setTitle(book.getTitle());
                    existing.setAuthor(book.getAuthor());
                    existing.setIsbn(book.getIsbn());
                    existing.setPublishedDate(book.getPublishedDate());
                    existing.setGenre(book.getGenre());
                    return repo.save(existing);
                })
                .orElse(null);
    }

    public void delete(Long id){
        repo.deleteById(id);
    }

    //Consultes extra
    public Book getByIsbn(String isbn){
        return addSimulatedPrice(repo.findByIsbn(isbn));
    }

    public List<Book> getByAuthor(String author){
        return addSimulatedPrices(repo.findByAuthor(author));
    }

    public List<Book> getPageByAuthor(String author, int page, int size){
        var result = repo.findByAuthor(author, PageRequest.of(page, size, Sort.by("id")));
        return addSimulatedPrices(result.getContent());
    }

    public List<Book> getTop5ByAuthorNative(String author){
        return addSimulatedPrices(repo.searchTop5ByAuthor(author));
    }
    public List<Book> getTop5ByAuthor(String author){
        return getPageByAuthor(author, 0, 5);
    }

    public List<Book> searchByTitle(String keyword){
        return addSimulatedPrices(repo.findByTitleContaining(keyword));
    }

    public List<Book> getByGenreOrdered(Genre genre){
        return addSimulatedPrices(repo.findByGenreOrderByPublishedDateDesc(genre));
    }

    public List<Book> getBooksInYear(int year){
        return addSimulatedPrices(repo.findBooksPublishedInYear(year));
    }

    public long countBooksByAuthorAndGenre(String author, Genre genre){
        return repo.countBooksByAuthorAndGenre(author, genre);
    }

    private Book addSimulatedPrice(Book b){
        if (b != null){
            BigDecimal price = BigDecimal.valueOf(10 + (90 * random.nextDouble()))
                    .setScale(2, RoundingMode.HALF_UP);
            b.setCurrentPrice(price);
        }
        return b;
    }

    public List<Book> addSimulatedPrices(List<Book> books){
        books.forEach(this::addSimulatedPrice);
        return books;
    }


}
