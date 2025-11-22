package hu.progmasters.vizsgaremek.exceptionhandling.exceptions;

import hu.progmasters.vizsgaremek.domain.Recipe;

public class FoundRecipeException extends RuntimeException {

    private final Recipe recipe;

    public FoundRecipeException(Recipe recipe) {
        this.recipe = recipe;
    }

    public Recipe getRecipe() {
        return recipe;
    }
}
