package com.axeldorf.showcase.application.product.port;

import com.axeldorf.showcase.domain.model.Product;

/**
 * Inbound Port for creating a new Product.
 * Encapsulates the core business logic required for entity creation.
 */
public interface CreateProductUseCase {

    /**
     * Executes the creation process.
     *
     * @param product the entity to create
     * @return the newly created entity
     */
    Product execute(Product product);
}