package com.axeldorf.showcase.infrastructure.adapter.in.customerorder.apidoc;

import com.axeldorf.showcase.infrastructure.adapter.in.customerorder.CustomerOrderRequestDto;
import com.axeldorf.showcase.infrastructure.adapter.in.customerorder.CustomerOrderResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Operation(
    summary = "Create a new CustomerOrder",
    description = "Validates constraints and creates an entity in the domain"
)
@RequestBody(
    description = "Payload to create a CustomerOrder",
    required = true,
    content = @Content(
        mediaType = "application/json",
        schema = @Schema(implementation = CustomerOrderRequestDto.class)
    )
)
@ApiResponses({
    @ApiResponse(
        responseCode = "201",
        description = "CustomerOrder created successfully",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = CustomerOrderResponseDto.class)
        )
    ),
    @ApiResponse(
        responseCode = "400",
        description = "Validation error (JSR-380)",
        content = @Content
    )
})
public @interface CreateCustomerOrderDocumentation {
}