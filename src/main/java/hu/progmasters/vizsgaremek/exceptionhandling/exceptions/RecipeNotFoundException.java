package hu.progmasters.vizsgaremek.exceptionhandling.exceptions;

public class RecipeNotFoundException extends RuntimeException {

    private final int id;

    public RecipeNotFoundException(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
