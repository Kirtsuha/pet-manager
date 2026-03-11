package net.baradavka.petmanagement.exceptions;

public class BusinessException extends RuntimeException {
    public String errorCode;
    public BusinessException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }
}
