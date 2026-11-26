package com.axeldorf.showcase.application.customerorder.service;

import com.axeldorf.showcase.application.customerorder.port.CreateCustomerOrderUseCase;
import com.axeldorf.showcase.domain.exception.UndefinedEntityException;
import com.axeldorf.showcase.domain.model.CustomerOrder;
import com.axeldorf.showcase.domain.port.CustomerOrderPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of {@link CreateCustomerOrderUseCase}.
 * Orchestrates the creation process and delegates persistence to the outbound port.
 */
@Service
public class CreateCustomerOrderUseCaseImpl implements CreateCustomerOrderUseCase {

    private final CustomerOrderPort port;

    public CreateCustomerOrderUseCaseImpl(CustomerOrderPort port) {
        this.port = port;
    }

    /**
     * Executes the creation process.
     *
     * @param customerOrder the entity to create
     * @return the newly created entity
     */
    @Override
    @Transactional
    public CustomerOrder execute(CustomerOrder customerOrder) {
        if (customerOrder == null) {
            throw new UndefinedEntityException("CustomerOrder");
        }
        return port.save(customerOrder);
    }
}