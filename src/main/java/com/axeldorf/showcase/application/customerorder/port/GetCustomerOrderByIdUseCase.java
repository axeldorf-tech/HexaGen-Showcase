package com.axeldorf.showcase.application.customerorder.port;

import com.axeldorf.showcase.domain.model.CustomerOrder;

/**
 * Inbound Port for retrieving a CustomerOrder by its unique identifier.
 */
public interface GetCustomerOrderByIdUseCase {

    /**
     * Executes the retrieval process.
     *
     * @param id the unique identifier of the entity
     * @return the found entity
     */
    CustomerOrder execute(Integer id);
}