package com.axeldorf.showcase.application.customer.port;

import com.axeldorf.showcase.domain.model.Customer;

/**
 * Inbound Port for creating a new Customer.
 * Encapsulates the core business logic required for entity creation.
 */
public interface CreateCustomerUseCase {

    /**
     * Executes the creation process.
     *
     * @param customer the entity to create
     * @return the newly created entity
     */
    Customer execute(Customer customer);
}