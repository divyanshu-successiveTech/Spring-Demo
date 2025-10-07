package com.bookstore.BookStore.Controllers;

import com.bookstore.BookStore.Entities.Category;
import com.bookstore.BookStore.Services.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/category")
public class CategoryController {
    private final CategoryService service;

    public CategoryController(CategoryService service){
        this.service= service;
    }

    @GetMapping
    public ResponseEntity<List<Category>> getCategories(){
        return ResponseEntity.ok(service.getAllCategories());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> getSingleCategory(@PathVariable Long id){

        Optional<Category> category= service.getCategoryById(id);

        if(category.isPresent()){

            return ResponseEntity.ok(category.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Category> addCategory(@RequestBody Category newCategory){

       return ResponseEntity.ok(service.addCategory(newCategory));

    }

    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long id,@RequestBody Category updatedCategory){

        Category category = service.updateCategory(id, updatedCategory);

        if(category!=null){
            ResponseEntity.ok(category);
        }
        return ResponseEntity.notFound().build();
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id){
        boolean result = service.deleteCategory(id);

        if(result){
            return  ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();

    }




}
