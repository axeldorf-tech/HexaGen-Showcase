package com.axeldorf.showcase.application.customer.service;

import com.axeldorf.showcase.application.customer.port.GetAllCustomerUseCase;
import com.axeldorf.showcase.domain.model.Customer;
import com.axeldorf.showcase.domain.port.CustomerPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * Implementation of {@link GetAllCustomerUseCase}.
 * Orchestrates the retrieval process for multiple entities and delegates persistence to the outbound port.
 */
@Service
public class GetAllCustomerUseCaseImpl implements GetAllCustomerUseCase {

    private final CustomerPort port;

    public GetAllCustomerUseCaseImpl(CustomerPort port) {
        this.port = port;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Customer> execute() {
        return port.findAll();
    }
}