package com.axeldorf.showcase.application.customerorder.service;

import com.axeldorf.showcase.application.customerorder.port.GetAllCustomerOrderUseCase;
import com.axeldorf.showcase.domain.model.CustomerOrder;
import com.axeldorf.showcase.domain.port.CustomerOrderPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementation of {@link GetAllCustomerOrderUseCase}.
 * Orchestrates the retrieval process for multiple entities and delegates persistence to the outbound port.
 */
@Service
public class GetAllCustomerOrderUseCaseImpl implements GetAllCustomerOrderUseCase {

    private final CustomerOrderPort port;

    public GetAllCustomerOrderUseCaseImpl(CustomerOrderPort port) {
        this.port = port;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CustomerOrder> execute() {
        return port.findAll();
    }
}