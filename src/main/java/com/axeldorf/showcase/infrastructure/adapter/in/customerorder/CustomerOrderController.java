package com.axeldorf.showcase.infrastructure.adapter.in.customerorder;

import com.axeldorf.showcase.application.customerorder.port.*;
import com.axeldorf.showcase.domain.model.CustomerOrder;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.axeldorf.showcase.infrastructure.adapter.in.customerorder.apidoc.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for CustomerOrder.
 * <p>
 * Layer: Infrastructure (Input Adapter - Web)<br>
 * Feature: CustomerOrder<br>
 * Responsibilities: Handles incoming HTTP requests, orchestrates atomic Use Cases,
 * and maps Domain entities to/from Data Transfer Objects (DTOs).
 * </p>
 */
@RestController
@RequestMapping("/api/v1/customerOrders")
@Tag(name = "CustomerOrder API", description = "Endpoints for managing CustomerOrder domain entities")
public class CustomerOrderController {

    private final CreateCustomerOrderUseCase createUseCase;
    private final GetCustomerOrderByIdUseCase getByIdUseCase;
    private final GetAllCustomerOrderUseCase getAllUseCase;
    private final UpdateCustomerOrderUseCase updateUseCase;
    private final DeleteCustomerOrderUseCase deleteUseCase;

    private final CustomerOrderWebMapper mapper;

    public CustomerOrderController(
            CreateCustomerOrderUseCase createUseCase,
            GetCustomerOrderByIdUseCase getByIdUseCase,
            GetAllCustomerOrderUseCase getAllUseCase,
            UpdateCustomerOrderUseCase updateUseCase,
            DeleteCustomerOrderUseCase deleteUseCase,
            CustomerOrderWebMapper mapper) {
        this.createUseCase = createUseCase;
        this.getByIdUseCase = getByIdUseCase;
        this.getAllUseCase = getAllUseCase;
        this.updateUseCase = updateUseCase;
        this.deleteUseCase = deleteUseCase;
        this.mapper = mapper;
    }


    @CreateCustomerOrderDocumentation
    @PostMapping
    public ResponseEntity<CustomerOrderResponseDto> create(@Valid @RequestBody CustomerOrderRequestDto request) {
        CustomerOrder domainEntity = mapper.toDomain(request);
        CustomerOrder created = createUseCase.execute(domainEntity);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponseDto(created));
    }

    @GetCustomerOrderDocumentation
    @GetMapping("/{id}")
    public ResponseEntity<CustomerOrderResponseDto> getById(@PathVariable Integer id) {
        CustomerOrder entity = getByIdUseCase.execute(id);
        return ResponseEntity.ok(mapper.toResponseDto(entity));
    }

    @GetAllCustomerOrderDocumentation
    @GetMapping
    public ResponseEntity<List<CustomerOrderResponseDto>> getAll() {
        List<CustomerOrderResponseDto> list = getAllUseCase.execute().stream()
                .map(mapper::toResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @UpdateCustomerOrderDocumentation
    @PutMapping("/{id}")
    public ResponseEntity<CustomerOrderResponseDto> update(@PathVariable Integer id, @Valid @RequestBody CustomerOrderRequestDto request) {
        CustomerOrder domainEntity = mapper.toDomain(request);
        CustomerOrder updated = updateUseCase.execute(id, domainEntity);
        return ResponseEntity.ok(mapper.toResponseDto(updated));
    }

    @DeleteCustomerOrderDocumentation
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        deleteUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}