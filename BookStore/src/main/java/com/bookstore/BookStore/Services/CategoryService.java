package com.bookstore.BookStore.Services;

import com.bookstore.BookStore.Entities.Category;
import com.bookstore.BookStore.Repositories.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private final CategoryRepository repo;

    public CategoryService(CategoryRepository repo){
        this.repo= repo;
    }

    public List<Category> getAllCategories(){
        return repo.findAll();

    }

    public Optional<Category> getCategoryById(Long id){

        return repo.findById(id);
    }

    public Category addCategory(Category category){
        return repo.save(category);

    }

    public Category updateCategory(Long id,Category updatedCategory){
        Optional<Category> categoryOptional = repo.findById(id);

        if(categoryOptional.isPresent()){
            Category category = categoryOptional.get();

            category.setName(updatedCategory.getName());

            return repo.save(category);
        }
        return null;
    }


    public boolean deleteCategory(Long id){
        if(repo.existsById(id)){
            repo.deleteById(id);
            return true;
        }
        return false;

    }
}
