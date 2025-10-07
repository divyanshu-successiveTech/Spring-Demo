package com.bookstore.BookStore.Controllers;

import com.bookstore.BookStore.Entities.Book;
import com.bookstore.BookStore.Services.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
public class BookController {


    private final BookService service;

    public BookController(BookService service){
        this.service= service;
    }


    @GetMapping
    public ResponseEntity<List<Book>> getBooks(){
        return ResponseEntity.ok(service.getAllBooks());
    }

    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book){
        return ResponseEntity.ok(service.addBook(book));

    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getSingleBook(@PathVariable Long id){

        Optional<Book> book = service.getBookById(id);
        if(book.isPresent()){
            return ResponseEntity.ok(book.get());
        }
        return ResponseEntity.notFound().build();
    }


    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id,@RequestBody Book book){

        Book updatedBook = service.updateBookById(id,book);

        if(updatedBook != null){
            return ResponseEntity.ok(updatedBook);
        }
        return ResponseEntity.notFound().build();

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id){
        boolean result = service.deleteBookById(id);
        if(result){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
