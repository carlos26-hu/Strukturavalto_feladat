package hu.progmasters.vizsgaremek.exceptionhandling.exceptions;

import hu.progmasters.vizsgaremek.domain.User;

public class FoundUserException extends RuntimeException {

    private final User user;

    public FoundUserException(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }
}
