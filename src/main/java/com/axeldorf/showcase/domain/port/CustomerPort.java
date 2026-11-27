package com.axeldorf.showcase.domain.port;

import com.axeldorf.showcase.domain.model.Customer;
import java.util.List;
import java.util.Optional;



/**
 * Outbound Port for Customer.
 * Defines the contract for data operations without exposing infrastructure details.
 */
public interface CustomerPort {

    /**
     * Persists the given Customer entity.
     *
     * @param customer the domain entity to save
     * @return the saved entity
     */
    Customer save(Customer customer);

    /**
     * Retrieves a Customer by its unique identifier.
     *
     * @param id the unique identifier
     * @return an Optional containing the entity if found, empty otherwise
     */
    Optional<Customer> findById(Integer id);

    /**
     * Retrieves all Customer entities.
     *
     * @return a list of all domain entities
     */
    List<Customer> findAll();

    /**
     * Deletes a Customer by its unique identifier.
     *
     * @param id the unique identifier
     */
    void deleteById(Integer id);
}