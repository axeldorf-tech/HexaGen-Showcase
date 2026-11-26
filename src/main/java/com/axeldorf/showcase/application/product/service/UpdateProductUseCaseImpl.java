package com.axeldorf.showcase.application.product.service;

import com.axeldorf.showcase.application.product.port.UpdateProductUseCase;
import com.axeldorf.showcase.domain.model.Product;
import com.axeldorf.showcase.domain.port.ProductPort;
import com.axeldorf.showcase.domain.exception.UndefinedIdException;
import com.axeldorf.showcase.domain.exception.ResourceNotFoundException;
import com.axeldorf.showcase.domain.exception.UndefinedEntityException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


/**
 * Implementation of {@link UpdateProductUseCase}.
 * Orchestrates the update process and delegates persistence to the outbound port.
 */
@Service
public class UpdateProductUseCaseImpl implements UpdateProductUseCase {

    private final ProductPort port;

    public UpdateProductUseCaseImpl(ProductPort port) {
        this.port = port;
    }


    /**
     * Executes the update process.
     *
     * @param id      the unique identifier of the entity to update
     * @param product the entity containing the updated data
     * @return the updated entity
     */
    @Override
    @Transactional
    public Product execute(Integer id, Product product) {
        if (id == null) {
            throw new UndefinedIdException("Product");
        }
        if (product == null) {
            throw new UndefinedEntityException("Product");
        }

        // Validación de existencia previa
        port.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Product", String.valueOf(id))
            );

        return port.save(product);
    }
}