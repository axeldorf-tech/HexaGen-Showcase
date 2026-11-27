package com.axeldorf.showcase.application.product.service;

import com.axeldorf.showcase.application.product.port.GetAllProductUseCase;
import com.axeldorf.showcase.domain.model.Product;
import com.axeldorf.showcase.domain.port.ProductPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * Implementation of {@link GetAllProductUseCase}.
 * Orchestrates the retrieval process for multiple entities and delegates persistence to the outbound port.
 */
@Service
public class GetAllProductUseCaseImpl implements GetAllProductUseCase {

    private final ProductPort port;

    public GetAllProductUseCaseImpl(ProductPort port) {
        this.port = port;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> execute() {
        return port.findAll();
    }
}