package com.axeldorf.showcase.application.customer.service;

import com.axeldorf.showcase.application.customer.port.GetPaginatedCustomerUseCase;
import com.axeldorf.showcase.domain.model.Customer;
import com.axeldorf.showcase.domain.port.CustomerPort;
import com.axeldorf.showcase.application.common.PaginationCommand;
import com.axeldorf.showcase.domain.common.PageResult;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of {@link GetPaginatedCustomerUseCase}.
 * Orchestrates the retrieval process for multiple entities and delegates persistence to the outbound port.
 */
@Service
public class GetPaginatedCustomerUseCaseImpl implements GetPaginatedCustomerUseCase {

    private final CustomerPort port;

    public GetPaginatedCustomerUseCaseImpl(CustomerPort port) {
        this.port = port;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResult<Customer> execute(PaginationCommand command) {
        return port.findAll(command);
    }
}