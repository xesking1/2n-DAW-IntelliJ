package cat.paucasesnovescifp.unitat2_2627.domain.entity;

import cat.paucasesnovescifp.unitat2_2627.domain.enums.Genre;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "BOOK", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"title", "author"})
})
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false, length = 100)
    private String author;

    @Column(nullable = false, length = 13, unique = true)
    private String isbn;

    @Column
    private LocalDate publishedDate;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    //Exemple de dada que NO volem persistir - No es desa a BBDD
    /*
        quan es útil?
            - El camp sols te sentit per la lògica de l'aplicació (flag temporal...)
            - Volem el camp "calculat". Atribut derivat, tipus edat a partir de data de naixement
            - Quan desar-ho seria redundant i romp la normalització
     */
    @Transient
    private BigDecimal currentPrice;


    //constructors
    public Book(){}

    public void setId(Long id) {
        this.id = id;
    }

    public Book(String title, String author, String isbn,
                LocalDate publishedDate, Genre genre){
        //Atributs transient no van a l'insert, per lo tant tampoc al constructor
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publishedDate = publishedDate;
        this.genre = genre;
        this.currentPrice = BigDecimal.ZERO;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public LocalDate getPublishedDate() {
        return publishedDate;
    }

    public void setPublishedDate(LocalDate publishedDate) {
        this.publishedDate = publishedDate;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public BigDecimal getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(BigDecimal currentPrice) {
        this.currentPrice = currentPrice;
    }
//getters & setters

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}
