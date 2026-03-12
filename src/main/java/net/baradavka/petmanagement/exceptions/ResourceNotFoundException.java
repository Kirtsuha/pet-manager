package net.baradavka.petmanagement.exceptions;

public class ResourceNotFoundException extends BusinessException {
    public ResourceNotFoundException(String message) {
        super(message, "NOT_FOUND");
    }
}
