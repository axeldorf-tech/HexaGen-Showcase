package com.axeldorf.showcase.application.product.service;

import com.axeldorf.showcase.application.product.port.CreateProductUseCase;
import com.axeldorf.showcase.domain.exception.UndefinedEntityException;
import com.axeldorf.showcase.domain.model.Product;
import com.axeldorf.showcase.domain.port.ProductPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of {@link CreateProductUseCase}.
 * Orchestrates the creation process and delegates persistence to the outbound port.
 */
@Service
public class CreateProductUseCaseImpl implements CreateProductUseCase {

    private final ProductPort port;

    public CreateProductUseCaseImpl(ProductPort port) {
        this.port = port;
    }

    /**
     * Executes the creation process.
     *
     * @param product the entity to create
     * @return the newly created entity
     */
    @Override
    @Transactional
    public Product execute(Product product) {
        if (product == null) {
            throw new UndefinedEntityException("Product");
        }
        return port.save(product);
    }
}