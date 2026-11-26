package com.axeldorf.showcase.application.customerorder.service;

import com.axeldorf.showcase.application.customerorder.port.UpdateCustomerOrderUseCase;
import com.axeldorf.showcase.domain.model.CustomerOrder;
import com.axeldorf.showcase.domain.port.CustomerOrderPort;
import com.axeldorf.showcase.domain.exception.UndefinedIdException;
import com.axeldorf.showcase.domain.exception.ResourceNotFoundException;
import com.axeldorf.showcase.domain.exception.UndefinedEntityException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


/**
 * Implementation of {@link UpdateCustomerOrderUseCase}.
 * Orchestrates the update process and delegates persistence to the outbound port.
 */
@Service
public class UpdateCustomerOrderUseCaseImpl implements UpdateCustomerOrderUseCase {

    private final CustomerOrderPort port;

    public UpdateCustomerOrderUseCaseImpl(CustomerOrderPort port) {
        this.port = port;
    }


    /**
     * Executes the update process.
     *
     * @param id            the unique identifier of the entity to update
     * @param customerOrder the entity containing the updated data
     * @return the updated entity
     */
    @Override
    @Transactional
    public CustomerOrder execute(Integer id, CustomerOrder customerOrder) {
        if (id == null) {
            throw new UndefinedIdException("CustomerOrder");
        }
        if (customerOrder == null) {
            throw new UndefinedEntityException("CustomerOrder");
        }

        // Validación de existencia previa
        port.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("CustomerOrder", String.valueOf(id))
            );

        return port.save(customerOrder);
    }
}