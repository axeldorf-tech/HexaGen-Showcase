package com.axeldorf.showcase.application.customer.port;

import com.axeldorf.showcase.domain.model.Customer;
import com.axeldorf.showcase.application.common.PaginationCommand;
import com.axeldorf.showcase.domain.common.PageResult;

/**
 * Inbound Port for retrieving Customer entities.
 */
public interface GetPaginatedCustomerUseCase {

    /**
     * Executes the retrieval process for a paginated list of entities.
     *
     * @param command the pagination and sorting parameters
     * @return a page result containing the entities
     */
    PageResult<Customer> execute(PaginationCommand command);
}