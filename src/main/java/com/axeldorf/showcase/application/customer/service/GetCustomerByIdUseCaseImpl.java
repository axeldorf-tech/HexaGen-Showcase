package com.axeldorf.showcase.application.customer.service;

import com.axeldorf.showcase.application.customer.port.GetCustomerByIdUseCase;
import com.axeldorf.showcase.domain.model.Customer;
import com.axeldorf.showcase.domain.port.CustomerPort;
import com.axeldorf.showcase.domain.exception.UndefinedIdException;
import com.axeldorf.showcase.domain.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


/**
 * Implementation of {@link GetCustomerByIdUseCase}.
 * Orchestrates the retrieval process and delegates persistence to the outbound port.
 */
@Service
public class GetCustomerByIdUseCaseImpl implements GetCustomerByIdUseCase {

    private final CustomerPort port;

    public GetCustomerByIdUseCaseImpl(CustomerPort port) {
        this.port = port;
    }

    /**
     * Executes the retrieval process.
     *
     * @param id the unique identifier of the entity
     * @return the found entity
     */
    @Override
    @Transactional(readOnly = true)
    public Customer execute(Integer id) {
        if (id == null) {
            throw new UndefinedIdException("Customer");
        }
        return port.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Customer", String.valueOf(id))
            );
    }
}