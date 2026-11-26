package com.axeldorf.showcase.application.customer.service;

import com.axeldorf.showcase.application.customer.port.DeleteCustomerUseCase;
import com.axeldorf.showcase.domain.port.CustomerPort;
import com.axeldorf.showcase.domain.exception.UndefinedIdException;
import com.axeldorf.showcase.domain.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


/**
 * Implementation of {@link DeleteCustomerUseCase}.
 * Orchestrates the deletion process and delegates persistence to the outbound port.
 */
@Service
public class DeleteCustomerUseCaseImpl implements DeleteCustomerUseCase {

    private final CustomerPort port;

    public DeleteCustomerUseCaseImpl(CustomerPort port) {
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
            throw new UndefinedIdException("Customer");
        }

        port.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Customer", String.valueOf(id))
            );

        port.deleteById(id);
    }
}