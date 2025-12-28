package com.ga.food.controller;

import com.ga.food.model.Category;
import com.ga.food.model.Recipe;
import com.ga.food.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/api")
public class RecipeController {
    private RecipeService recipeService;

    @Autowired
    public void setRecipeService(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @PostMapping("/categories/{categoryId}/recipes")
    public Recipe createRecipe(@PathVariable(value = "categoryId") Long categoryId, @RequestBody Recipe recipeObject) {
        System.out.println("calling createRecipe ==> ");
        return recipeService.createRecipe(categoryId, recipeObject);
    }

    @GetMapping("/recipes")
    public List<Recipe> getRecipes() {
        System.out.println("calling getCategories ==>");
        return recipeService.getRecipes();
    }

    // READ
    @GetMapping(path ="/recipes/{recipeId}")
    public Optional<Recipe> getRecipe(@PathVariable Long recipeId) {
        System.out.println("Calling getRecipe ==>");
        return recipeService.getRecipe(recipeId);
    }
    // CRUD - U - HTTP PUT - will update a category
    @PutMapping(path = "/recipes/{recipeId}")
    public ResponseEntity<Recipe> updateRecipe(@PathVariable Long recipeId, @RequestBody Recipe recipeDetails) {
        System.out.println("Calling updateRecipe ==> ");
        return recipeService.updateRecipe(recipeId, recipeDetails);
    }
    // CRUD - D - HTTP DELETE - will remove the category from the database
    @DeleteMapping(path = "/recipes/{recipeId}")
    public Recipe deleteRecipe(@PathVariable Long recipeId) {
        System.out.println("Calling deleteRecipe ==> ");
        return recipeService.deleteRecipe(recipeId);
    }
}
