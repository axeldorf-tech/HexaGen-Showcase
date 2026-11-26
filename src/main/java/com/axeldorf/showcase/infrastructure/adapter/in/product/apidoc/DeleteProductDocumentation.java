package com.axeldorf.showcase.infrastructure.adapter.in.product.apidoc;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Operation(
    summary = "Delete Product",
    description = "Deletes a Product by its ID"
)
@Parameter(
    name = "id",
    description = "The ID of the Product to delete",
    required = true,
    example = "1"
)
@ApiResponses({
    @ApiResponse(
        responseCode = "204",
        description = "Entity deleted successfully"
    ),
    @ApiResponse(
        responseCode = "404",
        description = "Entity not found"
    )
})
public @interface DeleteProductDocumentation {
}