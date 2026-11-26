package com.axeldorf.showcase.application.product.port;

import com.axeldorf.showcase.domain.model.Product;
import com.axeldorf.showcase.application.common.PaginationCommand;
import com.axeldorf.showcase.domain.common.PageResult;

/**
 * Inbound Port for retrieving Product entities.
 */
public interface GetPaginatedProductUseCase {

    /**
     * Executes the retrieval process for a paginated list of entities.
     *
     * @param command the pagination and sorting parameters
     * @return a page result containing the entities
     */
    PageResult<Product> execute(PaginationCommand command);
}