package hu.progmasters.vizsgaremek.exceptionhandling.exceptions;

public class MachineNotFoundException extends RuntimeException {

    private final int id;

    public MachineNotFoundException(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
