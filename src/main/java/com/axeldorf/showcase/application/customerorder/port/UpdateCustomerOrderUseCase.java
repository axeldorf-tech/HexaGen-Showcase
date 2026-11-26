package com.axeldorf.showcase.application.customerorder.port;

import com.axeldorf.showcase.domain.model.CustomerOrder;

/**
 * Inbound Port for updating an existing CustomerOrder.
 */
public interface UpdateCustomerOrderUseCase {

    /**
     * Executes the update process.
     *
     * @param id            the unique identifier of the entity to update
     * @param customerOrder the entity containing the updated data
     * @return the updated entity
     */
    CustomerOrder execute(Integer id, CustomerOrder customerOrder);
}