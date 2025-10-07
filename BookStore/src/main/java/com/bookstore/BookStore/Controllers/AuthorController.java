package com.bookstore.BookStore.Controllers;

import com.bookstore.BookStore.Entities.Author;
import com.bookstore.BookStore.Services.AuthorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/author")
public class AuthorController {

    private final AuthorService service;

    public AuthorController(AuthorService service){
        this.service=service;

    }

    @GetMapping
    public ResponseEntity<List<Author>> getAllAuthors(){
        return ResponseEntity.ok(service.getAllAuthor());

    }

    @PostMapping
    public ResponseEntity<Author> addAuthor(@RequestBody Author newAuthor){
        return ResponseEntity.ok(service.addAuthor(newAuthor));

    }

    @GetMapping("/{id}")
    public ResponseEntity<Author> getAuthorById(@PathVariable Long id){

        Optional<Author> author = service.findAuthorById(id);

        if ((author.isPresent())){
            return ResponseEntity.ok(author.get());

        }
        return ResponseEntity.notFound().build();

    }

    @PutMapping("/{id}")
    public ResponseEntity<Author> updateAuthor(@PathVariable Long id ,@RequestBody Author updatedAuthor){
        Author author = service.updateAuthorById(id,updatedAuthor);

        if(author!=null){
            return ResponseEntity.ok(author);

        }
        return ResponseEntity.notFound().build();

    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> DeleteUser(@PathVariable Long id){
        boolean result = service.deleteAuthor(id);
        if (result){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}
