package com.axeldorf.showcase.application.customerorder.port;

import com.axeldorf.showcase.domain.model.CustomerOrder;

/**
 * Inbound Port for creating a new CustomerOrder.
 * Encapsulates the core business logic required for entity creation.
 */
public interface CreateCustomerOrderUseCase {

    /**
     * Executes the creation process.
     *
     * @param customerOrder the entity to create
     * @return the newly created entity
     */
    CustomerOrder execute(CustomerOrder customerOrder);
}