package hu.progmasters.vizsgaremek.exceptionhandling.exceptions;

public class PanelIdFoundException extends RuntimeException {

    private final Integer productId;

    public PanelIdFoundException(Integer productId) {
        this.productId = productId;
    }

    public Integer getProductId() {
        return productId;
    }
}
