package com.ga.food.service;

import com.ga.food.exception.InformationNotFoundException;
import com.ga.food.model.Category;
import com.ga.food.model.Recipe;
import com.ga.food.repository.CategoryRepository;
import com.ga.food.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecipeService {
    private CategoryRepository categoryRepository;
    private RecipeRepository recipeRepository;

    @Autowired
    public void setCategoryRepository(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Autowired
    public void setRecipeRepository(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    public Recipe createRecipe(Long categoryId, Recipe recipe) {
        System.out.println("Service calling createRecipe ==>");
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(()-> new InformationNotFoundException("Category with id" + categoryId + " not found."));
        recipe.setCategory(category);
        return recipeRepository.save(recipe);
    }

    public List<Recipe> getRecipes() {
        System.out.println("service calling getRecipes ==>");
        return recipeRepository.findAll();
    }

    public Optional<Recipe> getRecipe(Long recipeId) {
        System.out.println("Service Calling getRecipe");
        Optional<Recipe> recipe = recipeRepository.findById(recipeId);

        if(recipe.isPresent()) {
            return recipe;
        } else {
            throw new InformationNotFoundException("Category with Id " + recipeId + " not found!");
        }

    }

    public ResponseEntity<Recipe> updateRecipe(Long recipeId, Recipe recipeDetails) {
        System.out.println("Service calling updateRecipe");
        Recipe updateRecipe = recipeRepository.findById(recipeId)
                .orElseThrow(() -> new InformationNotFoundException("recipe not exist with id: " + recipeId));
        updateRecipe.setName(recipeDetails.getName());
        updateRecipe.setTime(recipeDetails.getTime());
        updateRecipe.setPortions(recipeDetails.getPortions());
        updateRecipe.setIngredients(recipeDetails.getIngredients());
        updateRecipe.setSteps(recipeDetails.getSteps());
        updateRecipe.setPublic(recipeDetails.isPublic());
        updateRecipe.setCategory(recipeDetails.getCategory());

        recipeRepository.save(updateRecipe);

        return ResponseEntity.ok(updateRecipe);
    }

    public Recipe deleteRecipe(Long recipeId) {
        System.out.println("service calling deleteRecipe ==>");

        Recipe recipe = recipeRepository.findById(recipeId)
                .orElseThrow(() -> new InformationNotFoundException("recipe with id " + recipeId + " not found"));

        recipeRepository.delete(recipe);
        return recipe;
    }
}
