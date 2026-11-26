package com.axeldorf.showcase.application.customer.port;

import com.axeldorf.showcase.domain.model.Customer;

/**
 * Inbound Port for updating an existing Customer.
 */
public interface UpdateCustomerUseCase {

    /**
     * Executes the update process.
     *
     * @param id       the unique identifier of the entity to update
     * @param customer the entity containing the updated data
     * @return the updated entity
     */
    Customer execute(Integer id, Customer customer);
}