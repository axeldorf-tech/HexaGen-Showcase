package com.axeldorf.showcase.infrastructure.adapter.in.product;

import com.axeldorf.showcase.application.product.port.*;
import com.axeldorf.showcase.domain.model.Product;
import com.axeldorf.showcase.application.common.PaginationCommand;
import com.axeldorf.showcase.domain.common.PageResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.axeldorf.showcase.infrastructure.adapter.in.product.apidoc.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Product.
 * <p>
 * Layer: Infrastructure (Input Adapter - Web)<br>
 * Feature: Product<br>
 * Responsibilities: Handles incoming HTTP requests, orchestrates atomic Use Cases,
 * and maps Domain entities to/from Data Transfer Objects (DTOs).
 * </p>
 */
@RestController
@RequestMapping("/api/v1/products")
@Tag(name = "Product API", description = "Endpoints for managing Product domain entities")
public class ProductController {

    private final CreateProductUseCase createUseCase;
    private final GetProductByIdUseCase getByIdUseCase;
    private final GetPaginatedProductUseCase getAllUseCase;
    private final UpdateProductUseCase updateUseCase;
    private final DeleteProductUseCase deleteUseCase;

    private final ProductWebMapper mapper;

    public ProductController(
        CreateProductUseCase createUseCase,
        GetProductByIdUseCase getByIdUseCase,
        GetPaginatedProductUseCase getAllUseCase,
        UpdateProductUseCase updateUseCase,
        DeleteProductUseCase deleteUseCase,
        ProductWebMapper mapper) {
        this.createUseCase = createUseCase;
        this.getByIdUseCase = getByIdUseCase;
        this.getAllUseCase = getAllUseCase;
        this.updateUseCase = updateUseCase;
        this.deleteUseCase = deleteUseCase;
        this.mapper = mapper;
    }


    @CreateProductDocumentation
    @PostMapping
    public ResponseEntity<ProductResponseDto> create(@Valid @RequestBody ProductRequestDto request) {
        Product domainEntity = mapper.toDomain(request);
        Product created = createUseCase.execute(domainEntity);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponseDto(created));
    }

    @GetProductDocumentation
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getById(@PathVariable Integer id) {
        Product entity = getByIdUseCase.execute(id);
        return ResponseEntity.ok(mapper.toResponseDto(entity));
    }

    @GetPaginatedProductDocumentation
    @GetMapping
    public ResponseEntity<PageResult<ProductResponseDto>> getAll(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "id") String sortBy,
        @RequestParam(defaultValue = "asc") String sortDirection) {

        PaginationCommand command = new PaginationCommand(page, size, sortBy, sortDirection);
        PageResult<Product> domainPage = getAllUseCase.execute(command);

        List<ProductResponseDto> dtoList = domainPage.content().stream()
            .map(mapper::toResponseDto)
            .collect(Collectors.toList());

        PageResult<ProductResponseDto> responsePage = new PageResult<>(
            dtoList,
            domainPage.pageNumber(),
            domainPage.pageSize(),
            domainPage.totalElements(),
            domainPage.totalPages(),
            domainPage.isLast()
        );

        return ResponseEntity.ok(responsePage);
    }

    @UpdateProductDocumentation
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDto> update(@PathVariable Integer id, @Valid @RequestBody ProductRequestDto request) {
        Product domainEntity = mapper.toDomain(request);
        Product updated = updateUseCase.execute(id, domainEntity);
        return ResponseEntity.ok(mapper.toResponseDto(updated));
    }

    @DeleteProductDocumentation
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        deleteUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}