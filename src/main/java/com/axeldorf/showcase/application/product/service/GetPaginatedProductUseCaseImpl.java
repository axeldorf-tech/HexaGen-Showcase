package com.axeldorf.showcase.application.product.service;

import com.axeldorf.showcase.application.product.port.GetPaginatedProductUseCase;
import com.axeldorf.showcase.domain.model.Product;
import com.axeldorf.showcase.domain.port.ProductPort;
import com.axeldorf.showcase.application.common.PaginationCommand;
import com.axeldorf.showcase.domain.common.PageResult;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of {@link GetPaginatedProductUseCase}.
 * Orchestrates the retrieval process for multiple entities and delegates persistence to the outbound port.
 */
@Service
public class GetPaginatedProductUseCaseImpl implements GetPaginatedProductUseCase {

    private final ProductPort port;

    public GetPaginatedProductUseCaseImpl(ProductPort port) {
        this.port = port;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResult<Product> execute(PaginationCommand command) {
        return port.findAll(command);
    }
}