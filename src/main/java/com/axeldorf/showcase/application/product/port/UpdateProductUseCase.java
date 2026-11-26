package com.axeldorf.showcase.application.product.port;

import com.axeldorf.showcase.domain.model.Product;

/**
 * Inbound Port for updating an existing Product.
 */
public interface UpdateProductUseCase {

    /**
     * Executes the update process.
     *
     * @param id      the unique identifier of the entity to update
     * @param product the entity containing the updated data
     * @return the updated entity
     */
    Product execute(Integer id, Product product);
}