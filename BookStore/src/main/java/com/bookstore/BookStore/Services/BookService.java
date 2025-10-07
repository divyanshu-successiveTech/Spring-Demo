package com.bookstore.BookStore.Services;

import com.bookstore.BookStore.Entities.Author;
import com.bookstore.BookStore.Entities.Book;
import com.bookstore.BookStore.Entities.Category;
import com.bookstore.BookStore.Repositories.AuthorRepository;
import com.bookstore.BookStore.Repositories.BookRepository;
import com.bookstore.BookStore.Repositories.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepo;
    private final AuthorRepository authorRepo;
    private final CategoryRepository categoryRepo;

    public BookService(BookRepository bookRepo, AuthorRepository authorRepo, CategoryRepository categoryRepo) {
        this.bookRepo = bookRepo;
        this.authorRepo = authorRepo;
        this.categoryRepo = categoryRepo;
    }

    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    public Book addBook(Book newBook) {

        Long authorId = newBook.getAuthor().getId();
        Optional<Author> authorOptional = authorRepo.findById(authorId);
        if (!authorOptional.isPresent()) {
            throw new RuntimeException("Author not found");
        }

        Author author = authorOptional.get();

        Long categoryId = newBook.getCategory().getId();
        Optional<Category> categoryOptional = categoryRepo.findById(categoryId);
        if (!categoryOptional.isPresent()) {
            throw new RuntimeException("Category not found");
        }

        Category category = categoryOptional.get();

        newBook.setAuthor(author);
        newBook.setCategory(category);

        return bookRepo.save(newBook);
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepo.findById(id);
    }

    public Book updateBookById(Long id, Book updatedBook) {
        Optional<Book> optionalBook = bookRepo.findById(id);

        if (optionalBook.isPresent()) {
            Book book = optionalBook.get();
            book.setName(updatedBook.getName());
            book.setPrice(updatedBook.getPrice());

            Long authorId = updatedBook.getAuthor().getId();
            Optional<Author> authorOptional = authorRepo.findById(authorId);
            if (!authorOptional.isPresent()) {
                throw new RuntimeException("Author not found");
            }
            Author author = authorOptional.get();

            Long categoryId = updatedBook.getCategory().getId();
            Optional<Category> categoryOptional = categoryRepo.findById(categoryId);
            if (!categoryOptional.isPresent()) {
                throw new RuntimeException("Category not found");
            }
            Category category = categoryOptional.get();

            book.setAuthor(author);
            book.setCategory(category);

            return bookRepo.save(book);
        }
        return null;
    }

    public boolean deleteBookById(Long id) {
        if (bookRepo.existsById(id)) {
            bookRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
