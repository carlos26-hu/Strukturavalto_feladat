package hu.progmasters.vizsgaremek.exceptionhandling.exceptions;

public class ProductNotFoundException extends RuntimeException {

    private final int id;

    public ProductNotFoundException(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
