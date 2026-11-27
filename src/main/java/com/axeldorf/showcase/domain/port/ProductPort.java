package com.axeldorf.showcase.domain.port;

import com.axeldorf.showcase.domain.model.Product;
import java.util.List;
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
     * Retrieves all Product entities.
     *
     * @return a list of all domain entities
     */
    List<Product> findAll();

    /**
     * Deletes a Product by its unique identifier.
     *
     * @param id the unique identifier
     */
    void deleteById(Integer id);
}