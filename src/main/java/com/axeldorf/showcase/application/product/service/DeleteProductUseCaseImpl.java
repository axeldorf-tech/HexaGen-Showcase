package com.axeldorf.showcase.application.product.service;

import com.axeldorf.showcase.application.product.port.DeleteProductUseCase;
import com.axeldorf.showcase.domain.port.ProductPort;
import com.axeldorf.showcase.domain.exception.UndefinedIdException;
import com.axeldorf.showcase.domain.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


/**
 * Implementation of {@link DeleteProductUseCase}.
 * Orchestrates the deletion process and delegates persistence to the outbound port.
 */
@Service
public class DeleteProductUseCaseImpl implements DeleteProductUseCase {

    private final ProductPort port;

    public DeleteProductUseCaseImpl(ProductPort port) {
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
            throw new UndefinedIdException("Product");
        }

        port.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Product", String.valueOf(id))
            );

        port.deleteById(id);
    }
}