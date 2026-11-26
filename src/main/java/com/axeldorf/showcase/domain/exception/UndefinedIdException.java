package com.axeldorf.showcase.domain.exception;

/**
 * Exception thrown when attempting to operate on a null identifier in Use Cases.
 */
public class UndefinedIdException extends DomainException {

    private static final String ERROR_CODE = "ERR_UNDEFINED_ID";
    private final String entityName;

    public UndefinedIdException(String entityName) {
        super(String.format("The identifier for the entity %s is not defined.", entityName), ERROR_CODE);
        this.entityName = entityName;
    }

    public String getEntityName() {
        return entityName;
    }
}