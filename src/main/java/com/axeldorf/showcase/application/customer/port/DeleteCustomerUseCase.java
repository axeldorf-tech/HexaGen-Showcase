package com.axeldorf.showcase.application.customer.port;


/**
 * Inbound Port for deleting a Customer by its unique identifier.
 */
public interface DeleteCustomerUseCase {

    /**
     * Executes the deletion process.
     *
     * @param id the unique identifier of the entity to delete
     */
    void execute(Integer id);
}