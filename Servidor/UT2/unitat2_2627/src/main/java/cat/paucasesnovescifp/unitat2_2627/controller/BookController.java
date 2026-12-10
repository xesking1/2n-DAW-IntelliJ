package cat.paucasesnovescifp.unitat2_2627.controller;

import cat.paucasesnovescifp.unitat2_2627.domain.entity.Book;
import cat.paucasesnovescifp.unitat2_2627.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
class BookController {
    private final BookService service;

    @Autowired
    public BookController(BookService service){
        this.service = service;
    }

    //Primer exemple amb 5 operacions de CRUD
    @GetMapping // GET /api/llibres mostra json amb tots els llibres
    public List<Book> getAll(){
        return service.getAll();
    }
    // /api/llibres/3 retorna json amb llibre amb id 3
    @GetMapping("/{id}") //id és param de mètode
    public Book getById(@PathVariable Long id){
        return service.getById(id);
    }

    //POST a /books significa INSERT a BBDD
    @PostMapping
    public Book create(@RequestBody Book book){
        return service.create(book);
    }

    //PUT a /books/{id} fa un UPDATE a BBDD WHERE ID = :id
    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @RequestBody Book book){
        return service.update(id, book);
    }

    //DELETE /books/{id} fa DELETE a BBDD WHERE ID = :id
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }

}
