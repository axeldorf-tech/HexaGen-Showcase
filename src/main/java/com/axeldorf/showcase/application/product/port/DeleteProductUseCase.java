package com.axeldorf.showcase.application.product.port;


/**
 * Inbound Port for deleting a Product by its unique identifier.
 */
public interface DeleteProductUseCase {

    /**
     * Executes the deletion process.
     *
     * @param id the unique identifier of the entity to delete
     */
    void execute(Integer id);
}