package hu.progmasters.vizsgaremek.exceptionhandling;

import hu.progmasters.vizsgaremek.exceptionhandling.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ValidationError>> handleValidationException(MethodArgumentNotValidException exception) {
        List<ValidationError> validationErrors = exception.getBindingResult().getFieldErrors().stream()
                .map(fieldError -> new ValidationError(fieldError.getField(), fieldError.getDefaultMessage()))
                .collect(Collectors.toList());
        return new ResponseEntity<>(validationErrors, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(FoundUserException.class)
    public ResponseEntity<List<ValidationError>> handleUserFound(FoundUserException exception) {
        ValidationError validationError = new ValidationError("User",
                "User with registration id " + exception.getUser().toString() + " is found.");
        return new ResponseEntity<>(List.of(validationError), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<List<ValidationError>> handleUserNotFound(UserNotFoundException exception) {
        ValidationError validationError = new ValidationError("User",
                "User with registration id " + exception.getId() + " is not found.");
        return new ResponseEntity<>(List.of(validationError), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MachineFoundException.class)
    public ResponseEntity<List<ValidationError>> handleMachineFound(MachineFoundException exception) {
        ValidationError validationError = new ValidationError("Machine",
                "Machine with machineNumber " + exception.getMachine().getMachineNumber() + " is found.");
        return new ResponseEntity<>(List.of(validationError), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MachineNotFoundException.class)
    public ResponseEntity<List<ValidationError>> handleMachineNotFound(MachineNotFoundException exception) {
        ValidationError validationError = new ValidationError("Machine",
                "Machine with id " + exception.getId() + " is not found.");
        return new ResponseEntity<>(List.of(validationError), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(FoundRecipeException.class)
    public ResponseEntity<List<ValidationError>> handleRecipeFound(FoundRecipeException exception) {
        ValidationError validationError = new ValidationError("Recipe",
                "Recipe with productcode " + exception.getRecipe().getProductCode() + " is found.");
        return new ResponseEntity<>(List.of(validationError), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(RecipeNotFoundException.class)
    public ResponseEntity<List<ValidationError>> handleRecipeNotFound(RecipeNotFoundException exception) {
        ValidationError validationError = new ValidationError("Recipe",
                "Recipe with id " + exception.getId() + " is not found.");
        return new ResponseEntity<>(List.of(validationError), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<List<ValidationError>> handleProductNotFound(ProductNotFoundException exception) {
        ValidationError validationError = new ValidationError("Product",
                "Product with id " + exception.getId() + " is not found.");
        return new ResponseEntity<>(List.of(validationError), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(PanelIdFoundException.class)
    public ResponseEntity<List<ValidationError>> handlePanelFound(PanelIdFoundException exception) {
        ValidationError validationError = new ValidationError("Product",
                "Panel build in Product, product id  " + exception.getProductId());
        return new ResponseEntity<>(List.of(validationError), HttpStatus.BAD_REQUEST);
    }
}
