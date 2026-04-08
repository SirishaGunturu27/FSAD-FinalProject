package com.recipeapp.service;

import com.recipeapp.model.Recipe;
import com.recipeapp.repository.RecipeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {

    private final RecipeRepository repo;

    public RecipeService(RecipeRepository repo) {
        this.repo = repo;
    }

    public List<Recipe> getAllRecipes() {
        return repo.findAll();
    }

    public Recipe addRecipe(Recipe recipe) {
        return repo.save(recipe);
    }
}