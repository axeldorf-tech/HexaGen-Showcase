package com.axeldorf.showcase.application.customerorder.service;

import com.axeldorf.showcase.application.customerorder.port.DeleteCustomerOrderUseCase;
import com.axeldorf.showcase.domain.port.CustomerOrderPort;
import com.axeldorf.showcase.domain.exception.UndefinedIdException;
import com.axeldorf.showcase.domain.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


/**
 * Implementation of {@link DeleteCustomerOrderUseCase}.
 * Orchestrates the deletion process and delegates persistence to the outbound port.
 */
@Service
public class DeleteCustomerOrderUseCaseImpl implements DeleteCustomerOrderUseCase {

    private final CustomerOrderPort port;

    public DeleteCustomerOrderUseCaseImpl(CustomerOrderPort port) {
        this.port = port;
    }


    /**
     * Executes the deletion process.
     *
     * @param id the unique identifier of the entity to delete
     */
    @Override
    @Transactional
    public void execute(Integer id) {
        if (id == null) {
            throw new UndefinedIdException("CustomerOrder");
        }

        port.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("CustomerOrder", String.valueOf(id))
            );

        port.deleteById(id);
    }
}