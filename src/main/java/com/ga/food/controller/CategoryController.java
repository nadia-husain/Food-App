package com.ga.food.controller;

import com.ga.food.model.Category;
import com.ga.food.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/api")
public class CategoryController {

    private CategoryService categoryService;

    @Autowired
    public void setCategoryService(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // CRUD - C - HTTP POST - to create a record (Category)
    @PostMapping("/categories/")
    public Category createCategory(@RequestBody Category categoryObject)  {
        System.out.println("Calling createCategory ==>");
        return categoryService.createCategory(categoryObject);
    }
    // CRUD - R - HTTP GET - to retrieve all records (categoryList) record by ID (category) from a database
    @GetMapping("/categories/")
    public List<Category> getCategories() {
        System.out.println("Calling getCategories ==> ");
        return categoryService.getCategories();
    }

    // READ
    @GetMapping(path ="/categories/{categoryId}")
    public Optional<Category> getCategory(@PathVariable Long categoryId) {
        System.out.println("Calling getCategory ==>");
        return categoryService.getCategory(categoryId);
    }
    // CRUD - U - HTTP PUT - will update a category
    @PutMapping(path = "/categories/{categoryId}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long categoryId, @RequestBody Category categoryDetails) {
        System.out.println("Calling updateCategory ==> ");
        return categoryService.updateCategory(categoryId, categoryDetails);
    }
    // CRUD - D - HTTP DELETE - will remove the category from the database
    @DeleteMapping(path = "/categories/{categoryId}")
    public Category deleteCategory(@PathVariable Long categoryId) {
        System.out.println("Calling deleteCategory ==> ");
        return categoryService.deleteCategory(categoryId);
    }

}
