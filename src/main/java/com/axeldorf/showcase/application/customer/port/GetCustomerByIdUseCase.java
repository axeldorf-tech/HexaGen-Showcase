package com.axeldorf.showcase.application.customer.port;

import com.axeldorf.showcase.domain.model.Customer;

/**
 * Inbound Port for retrieving a Customer by its unique identifier.
 */
public interface GetCustomerByIdUseCase {

    /**
     * Executes the retrieval process.
     *
     * @param id the unique identifier of the entity
     * @return the found entity
     */
    Customer execute(Integer id);
}