package com.axeldorf.showcase.domain.exception;

/**
 * Exception thrown when attempting to operate on a null entity in Use Cases.
 */
public class UndefinedEntityException extends DomainException {

    private static final String ERROR_CODE = "ERR_UNDEFINED_ENTITY";
    private final String entityName;

    public UndefinedEntityException(String entityName) {
        super(String.format("The entity %s to operate on is not defined.", entityName), ERROR_CODE);
        this.entityName = entityName;
    }

    public String getEntityName() {
        return entityName;
    }
}