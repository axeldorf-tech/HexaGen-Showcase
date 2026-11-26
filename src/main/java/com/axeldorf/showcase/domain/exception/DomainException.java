package com.axeldorf.showcase.domain.exception;

/**
 * Base abstract exception for all domain-level violations and errors.
 */
public abstract class DomainException extends RuntimeException {

    private final String errorCode;

    public DomainException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}