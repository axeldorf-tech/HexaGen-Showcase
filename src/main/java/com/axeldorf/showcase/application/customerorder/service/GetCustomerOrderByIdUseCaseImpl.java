package com.axeldorf.showcase.application.customerorder.service;

import com.axeldorf.showcase.application.customerorder.port.GetCustomerOrderByIdUseCase;
import com.axeldorf.showcase.domain.model.CustomerOrder;
import com.axeldorf.showcase.domain.port.CustomerOrderPort;
import com.axeldorf.showcase.domain.exception.UndefinedIdException;
import com.axeldorf.showcase.domain.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


/**
 * Implementation of {@link GetCustomerOrderByIdUseCase}.
 * Orchestrates the retrieval process and delegates persistence to the outbound port.
 */
@Service
public class GetCustomerOrderByIdUseCaseImpl implements GetCustomerOrderByIdUseCase {

    private final CustomerOrderPort port;

    public GetCustomerOrderByIdUseCaseImpl(CustomerOrderPort port) {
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
    public CustomerOrder execute(Integer id) {
        if (id == null) {
            throw new UndefinedIdException("CustomerOrder");
        }
        return port.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("CustomerOrder", String.valueOf(id))
            );
    }
}