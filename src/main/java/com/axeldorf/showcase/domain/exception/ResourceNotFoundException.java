package com.axeldorf.showcase.domain.exception;

/**
 * Thrown when a requested domain resource does not exist.
 */
public class ResourceNotFoundException extends DomainException {

    private static final String ERROR_CODE = "ERR_UNDEFINED_ENTITY";
    private final String entityName;

    public ResourceNotFoundException(String entityName, String entityId) {
        super(String.format("Entity %s with ID %s not found.", entityName, entityId), ERROR_CODE);
        this.entityName = entityName;
    }

    public String getEntityName() {
        return entityName;
    }
}