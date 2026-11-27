package com.axeldorf.showcase.application.product.port;

import com.axeldorf.showcase.domain.model.Product;
import java.util.List;

/**
 * Inbound Port for retrieving Product entities.
 */
public interface GetAllProductUseCase {

    /**
     * Executes the retrieval process for all entities.
     *
     * @return a list containing all entities
     */
    List<Product> execute();
}