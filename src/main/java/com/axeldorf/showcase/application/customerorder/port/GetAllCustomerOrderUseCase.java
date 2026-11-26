package com.axeldorf.showcase.application.customerorder.port;

import com.axeldorf.showcase.domain.model.CustomerOrder;

import java.util.List;

/**
 * Inbound Port for retrieving CustomerOrder entities.
 */
public interface GetAllCustomerOrderUseCase {

    /**
     * Executes the retrieval process for all entities.
     *
     * @return a list containing all entities
     */
    List<CustomerOrder> execute();
}