package com.axeldorf.showcase.application.customerorder.port;


/**
 * Inbound Port for deleting a CustomerOrder by its unique identifier.
 */
public interface DeleteCustomerOrderUseCase {

    /**
     * Executes the deletion process.
     *
     * @param id the unique identifier of the entity to delete
     */
    void execute(Integer id);
}