package com.axeldorf.showcase.application.product.port;

import com.axeldorf.showcase.domain.model.Product;

/**
 * Inbound Port for retrieving a Product by its unique identifier.
 */
public interface GetProductByIdUseCase {

    /**
     * Executes the retrieval process.
     *
     * @param id the unique identifier of the entity
     * @return the found entity
     */
    Product execute(Integer id);
}