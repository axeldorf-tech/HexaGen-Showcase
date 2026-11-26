package com.axeldorf.showcase.infrastructure.adapter.in.product;

import com.axeldorf.showcase.application.product.port.*;
import com.axeldorf.showcase.domain.model.Product;
import com.axeldorf.showcase.application.common.PaginationCommand;
import com.axeldorf.showcase.domain.common.PageResult;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * BDD Unit Tests for {@link ProductController}.
 */
@WebMvcTest(ProductController.class)
@DisplayName("ProductController Tests")
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CreateProductUseCase createUseCase;

    @MockBean
    private GetProductByIdUseCase getByIdUseCase;

    @MockBean
    private GetPaginatedProductUseCase getAllUseCase;

    @MockBean
    private UpdateProductUseCase updateUseCase;

    @MockBean
    private DeleteProductUseCase deleteUseCase;

    @MockBean
    private ProductWebMapper mapper;

    @Nested
    @DisplayName("POST /api/v1/products")
    class Create {
        @Test
        @DisplayName("should return 201 Created on successful entity creation")
        void shouldCreateEntity() throws Exception {
            // Given
            ProductRequestDto request = new ProductRequestDto();
            Product domain = new Product();
            ProductResponseDto response = new ProductResponseDto();

            when(mapper.toDomain(any())).thenReturn(domain);
            when(createUseCase.execute(domain)).thenReturn(domain);
            when(mapper.toResponseDto(domain)).thenReturn(response);

            // When & Then
            mockMvc.perform(post("/api/v1/products")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());
        }
    }

    @Nested
    @DisplayName("GET /api/v1/products/{id}")
    class GetById {
        @Test
        @DisplayName("should return 200 OK when entity is found")
        void shouldReturnEntity() throws Exception {
            // Given
            Integer id = 1;
            Product domain = new Product();
            ProductResponseDto response = new ProductResponseDto();

            when(getByIdUseCase.execute(id)).thenReturn(domain);
            when(mapper.toResponseDto(domain)).thenReturn(response);

            // When & Then
            mockMvc.perform(get("/api/v1/products/{id}", id))
                .andExpect(status().isOk());
        }
    }

    @Nested
    @DisplayName("GET /api/v1/products")
    class GetAll {
        @Test
        @DisplayName("should return 200 OK and a paginated list of entities")
        void shouldReturnPaginatedListOfEntities() throws Exception {
            // Given
            Product domain = new Product();
            ProductResponseDto response = new ProductResponseDto();

            PageResult<Product> domainPage = new PageResult<>(List.of(domain), 0, 10, 1L, 1, true);

            when(getAllUseCase.execute(any(PaginationCommand.class))).thenReturn(domainPage);
            when(mapper.toResponseDto(domain)).thenReturn(response);

            // When & Then
            mockMvc.perform(get("/api/v1/products")
                    .param("page", "0")
                    .param("size", "10"))
                .andExpect(status().isOk());
        }
    }

    @Nested
    @DisplayName("PUT /api/v1/products/{id}")
    class Update {
        @Test
        @DisplayName("should return 200 OK and the updated entity")
        void shouldUpdateEntity() throws Exception {
            // Given
            Integer id = 1;
            ProductRequestDto request = new ProductRequestDto();
            Product domain = new Product();
            ProductResponseDto response = new ProductResponseDto();

            when(mapper.toDomain(any())).thenReturn(domain);
            when(updateUseCase.execute(eq(id), any())).thenReturn(domain);
            when(mapper.toResponseDto(domain)).thenReturn(response);

            // When & Then
            mockMvc.perform(put("/api/v1/products/{id}", id)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
        }
    }

    @Nested
    @DisplayName("DELETE /api/v1/products/{id}")
    class Delete {
        @Test
        @DisplayName("should return 204 No Content on successful deletion")
        void shouldDeleteEntity() throws Exception {
            // Given
            Integer id = 1;

            // When & Then
            mockMvc.perform(delete("/api/v1/products/{id}", id))
                .andExpect(status().isNoContent());

            verify(deleteUseCase).execute(id);
        }
    }
}