package com.axeldorf.showcase.application.product.service;

import com.axeldorf.showcase.application.product.port.GetProductByIdUseCase;
import com.axeldorf.showcase.domain.model.Product;
import com.axeldorf.showcase.domain.port.ProductPort;
import com.axeldorf.showcase.domain.exception.UndefinedIdException;
import com.axeldorf.showcase.domain.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


/**
 * Implementation of {@link GetProductByIdUseCase}.
 * Orchestrates the retrieval process and delegates persistence to the outbound port.
 */
@Service
public class GetProductByIdUseCaseImpl implements GetProductByIdUseCase {

    private final ProductPort port;

    public GetProductByIdUseCaseImpl(ProductPort port) {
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
    public Product execute(Integer id) {
        if (id == null) {
            throw new UndefinedIdException("Product");
        }
        return port.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Product", String.valueOf(id))
            );
    }
}