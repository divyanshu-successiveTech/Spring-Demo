package com.bookstore.BookStore.Services;

import com.bookstore.BookStore.Entities.Author;
import com.bookstore.BookStore.Repositories.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {

    private final AuthorRepository repo;

    public AuthorService(AuthorRepository repo){
        this.repo=repo;
    }

    public List<Author> getAllAuthor(){
        return repo.findAll();
    }

    public Optional<Author> findAuthorById(Long id){
        return repo.findById(id);
    }


    public Author addAuthor(Author author){
        return repo.save(author);
    }

    public Author updateAuthorById(Long id,Author updatedAuthor){
        Optional<Author> authorOptional = repo.findById(id);

        if(authorOptional.isPresent()){
            Author author = authorOptional.get();
            author.setName(updatedAuthor.getName());

            return repo.save(author);
        }
        return null;
    }


    public boolean deleteAuthor(Long id){
        if(repo.existsById(id)){
            repo.deleteById(id);
            return true;
        }
        return false;

    }


}
