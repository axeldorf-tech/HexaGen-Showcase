package com.axeldorf.showcase.application.customer.port;

import com.axeldorf.showcase.domain.model.Customer;
import java.util.List;

/**
 * Inbound Port for retrieving Customer entities.
 */
public interface GetAllCustomerUseCase {

    /**
     * Executes the retrieval process for all entities.
     *
     * @return a list containing all entities
     */
    List<Customer> execute();
}