package com.axeldorf.showcase.application.customer.service;

import com.axeldorf.showcase.application.customer.port.UpdateCustomerUseCase;
import com.axeldorf.showcase.domain.model.Customer;
import com.axeldorf.showcase.domain.port.CustomerPort;
import com.axeldorf.showcase.domain.exception.UndefinedIdException;
import com.axeldorf.showcase.domain.exception.ResourceNotFoundException;
import com.axeldorf.showcase.domain.exception.UndefinedEntityException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


/**
 * Implementation of {@link UpdateCustomerUseCase}.
 * Orchestrates the update process and delegates persistence to the outbound port.
 */
@Service
public class UpdateCustomerUseCaseImpl implements UpdateCustomerUseCase {

    private final CustomerPort port;

    public UpdateCustomerUseCaseImpl(CustomerPort port) {
        this.port = port;
    }


    /**
     * Executes the update process.
     *
     * @param id       the unique identifier of the entity to update
     * @param customer the entity containing the updated data
     * @return the updated entity
     */
    @Override
    @Transactional
    public Customer execute(Integer id, Customer customer) {
        if (id == null) {
            throw new UndefinedIdException("Customer");
        }
        if (customer == null) {
            throw new UndefinedEntityException("Customer");
        }

        // Validación de existencia previa
        port.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Customer", String.valueOf(id))
            );

        return port.save(customer);
    }
}