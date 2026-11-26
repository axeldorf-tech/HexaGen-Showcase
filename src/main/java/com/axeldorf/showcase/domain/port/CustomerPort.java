package com.axeldorf.showcase.domain.port;

import com.axeldorf.showcase.domain.model.Customer;
import com.axeldorf.showcase.application.common.PaginationCommand;
import com.axeldorf.showcase.domain.common.PageResult;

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
     * Retrieves a paginated list of Customer entities.
     *
     * @param command the pagination and sorting parameters
     * @return a page result containing domain entities and metadata
     */
    PageResult<Customer> findAll(PaginationCommand command);

    /**
     * Deletes a Customer by its unique identifier.
     *
     * @param id the unique identifier
     */
    void deleteById(Integer id);
}