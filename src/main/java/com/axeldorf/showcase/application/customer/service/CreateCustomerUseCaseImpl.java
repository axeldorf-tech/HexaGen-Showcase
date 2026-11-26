package com.axeldorf.showcase.application.customer.service;

import com.axeldorf.showcase.application.customer.port.CreateCustomerUseCase;
import com.axeldorf.showcase.domain.exception.UndefinedEntityException;
import com.axeldorf.showcase.domain.model.Customer;
import com.axeldorf.showcase.domain.port.CustomerPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of {@link CreateCustomerUseCase}.
 * Orchestrates the creation process and delegates persistence to the outbound port.
 */
@Service
public class CreateCustomerUseCaseImpl implements CreateCustomerUseCase {

    private final CustomerPort port;

    public CreateCustomerUseCaseImpl(CustomerPort port) {
        this.port = port;
    }

    /**
     * Executes the creation process.
     *
     * @param customer the entity to create
     * @return the newly created entity
     */
    @Override
    @Transactional
    public Customer execute(Customer customer) {
        if (customer == null) {
            throw new UndefinedEntityException("Customer");
        }
        return port.save(customer);
    }
}