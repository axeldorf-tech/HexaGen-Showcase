package com.axeldorf.showcase.domain.port;

import com.axeldorf.showcase.domain.model.Product;
import com.axeldorf.showcase.application.common.PaginationCommand;
import com.axeldorf.showcase.domain.common.PageResult;

import java.util.Optional;


/**
 * Outbound Port for Product.
 * Defines the contract for data operations without exposing infrastructure details.
 */
public interface ProductPort {

    /**
     * Persists the given Product entity.
     *
     * @param product the domain entity to save
     * @return the saved entity
     */
    Product save(Product product);

    /**
     * Retrieves a Product by its unique identifier.
     *
     * @param id the unique identifier
     * @return an Optional containing the entity if found, empty otherwise
     */
    Optional<Product> findById(Integer id);

    /**
     * Retrieves a paginated list of Product entities.
     *
     * @param command the pagination and sorting parameters
     * @return a page result containing domain entities and metadata
     */
    PageResult<Product> findAll(PaginationCommand command);

    /**
     * Deletes a Product by its unique identifier.
     *
     * @param id the unique identifier
     */
    void deleteById(Integer id);
}