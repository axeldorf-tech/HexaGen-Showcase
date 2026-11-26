package com.axeldorf.showcase.infrastructure.adapter.in.product.apidoc;

import com.axeldorf.showcase.infrastructure.adapter.in.product.ProductResponseDto;
import com.axeldorf.showcase.domain.common.PageResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Operation(
    summary = "Get multiple Product entities",
    description = "Retrieves a list of Product entities (paginated)"
)
@ApiResponses({
    @ApiResponse(
        responseCode = "200",
        description = "Data retrieved successfully",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = PageResult.class)
        )
    )
})
public @interface GetPaginatedProductDocumentation {
}