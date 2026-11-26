package com.axeldorf.showcase.infrastructure.adapter.in.customer.apidoc;

import com.axeldorf.showcase.infrastructure.adapter.in.customer.CustomerRequestDto;
import com.axeldorf.showcase.infrastructure.adapter.in.customer.CustomerResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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
    summary = "Update Customer",
    description = "Updates an existing Customer by ID"
)
@Parameter(
    name = "id",
    description = "The ID of the Customer to update",
    required = true,
    example = "1"
)
@RequestBody(
    description = "Updated payload for Customer",
    required = true,
    content = @Content(
        mediaType = "application/json",
        schema = @Schema(implementation = CustomerRequestDto.class)
    )
)
@ApiResponses({
    @ApiResponse(
        responseCode = "200",
        description = "Entity updated successfully",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = CustomerResponseDto.class)
        )
    ),
    @ApiResponse(
        responseCode = "400",
        description = "Validation error",
        content = @Content
    ),
    @ApiResponse(
        responseCode = "404",
        description = "Entity not found",
        content = @Content
    )
})
public @interface UpdateCustomerDocumentation {
}