package hu.progmasters.vizsgaremek.exceptionhandling.exceptions;

import hu.progmasters.vizsgaremek.domain.Machine;

public class MachineFoundException extends RuntimeException {

    private final Machine machine;

    public MachineFoundException(Machine machine) {
        this.machine = machine;
    }

    public Machine getMachine() {
        return machine;
    }
}
