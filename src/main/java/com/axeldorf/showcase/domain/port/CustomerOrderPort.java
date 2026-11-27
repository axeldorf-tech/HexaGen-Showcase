package com.axeldorf.showcase.domain.port;

import com.axeldorf.showcase.domain.model.CustomerOrder;
import java.util.List;
import java.util.Optional;



/**
 * Outbound Port for CustomerOrder.
 * Defines the contract for data operations without exposing infrastructure details.
 */
public interface CustomerOrderPort {

    /**
     * Persists the given CustomerOrder entity.
     *
     * @param customerOrder the domain entity to save
     * @return the saved entity
     */
    CustomerOrder save(CustomerOrder customerOrder);

    /**
     * Retrieves a CustomerOrder by its unique identifier.
     *
     * @param id the unique identifier
     * @return an Optional containing the entity if found, empty otherwise
     */
    Optional<CustomerOrder> findById(Integer id);

    /**
     * Retrieves all CustomerOrder entities.
     *
     * @return a list of all domain entities
     */
    List<CustomerOrder> findAll();

    /**
     * Deletes a CustomerOrder by its unique identifier.
     *
     * @param id the unique identifier
     */
    void deleteById(Integer id);
}