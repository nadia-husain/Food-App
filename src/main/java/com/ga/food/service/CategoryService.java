package com.ga.food.service;

import com.ga.food.exception.InformationExistException;
import com.ga.food.exception.InformationNotFoundException;
import com.ga.food.model.Category;
import com.ga.food.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private CategoryRepository categoryRepository;
    private CategoryService categoryService;

    @Autowired
    public void setCategoryRepository(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category createCategory(Category categoryObject)  {
        System.out.println("Service Calling createCategory ==>");

        Category category = categoryRepository.findByName(categoryObject.getName());

        if(category != null) {
            throw new InformationExistException("category with name " + category.getName() + " already exists");
        } else {
            return categoryRepository.save(categoryObject);
        }
    }

    public List<Category> getCategories() {
        System.out.println("service calling getCategories ==> ");
        return categoryRepository.findAll();
    }

    public Optional<Category> getCategory(Long categoryId) {
        System.out.println("Service Calling getCategory");
        Optional<Category> category = categoryRepository.findById(categoryId);

        if(category.isPresent()) {
            return category;
        } else {
            throw new InformationNotFoundException("Category with Id " + categoryId + " not found!");
        }

    }

    public ResponseEntity<Category> updateCategory(Long categoryId, Category categoryDetails) {
        System.out.println("Service calling updateCategory");
        Category updateCategory = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new InformationNotFoundException("category not exist with id: " + categoryId));
        updateCategory.setName(categoryDetails.getName());
        updateCategory.setDescription(categoryDetails.getDescription());

        categoryRepository.save(updateCategory);

        return ResponseEntity.ok(updateCategory);
    }

    public Category deleteCategory(Long categoryId) {
        System.out.println("service calling deleteCategory ==>");

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new InformationNotFoundException("category with id " + categoryId + " not found"));

        categoryRepository.delete(category);
        return category;
    }

}
