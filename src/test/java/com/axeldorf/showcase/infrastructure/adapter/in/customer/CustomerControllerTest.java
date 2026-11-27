package com.axeldorf.showcase.infrastructure.adapter.in.customer;

import com.axeldorf.showcase.application.customer.port.*;
import com.axeldorf.showcase.domain.model.Customer;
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
 * BDD Unit Tests for {@link CustomerController}.
 */
@WebMvcTest(CustomerController.class)
@DisplayName("CustomerController Tests")
class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CreateCustomerUseCase createUseCase;

    @MockBean
    private GetCustomerByIdUseCase getByIdUseCase;

    @MockBean
    private GetAllCustomerUseCase getAllUseCase;

    @MockBean
    private UpdateCustomerUseCase updateUseCase;

    @MockBean
    private DeleteCustomerUseCase deleteUseCase;

    @MockBean
    private CustomerWebMapper mapper;

    @Nested
    @DisplayName("POST /api/v1/customers")
    class Create {
        @Test
        @DisplayName("should return 201 Created on successful entity creation")
        void shouldCreateEntity() throws Exception {
            // Given
            CustomerRequestDto request = new CustomerRequestDto();
            Customer domain = new Customer();
            CustomerResponseDto response = new CustomerResponseDto();

            when(mapper.toDomain(any())).thenReturn(domain);
            when(createUseCase.execute(domain)).thenReturn(domain);
            when(mapper.toResponseDto(domain)).thenReturn(response);

            // When & Then
            mockMvc.perform(post("/api/v1/customers")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isCreated());
        }
    }

    @Nested
    @DisplayName("GET /api/v1/customers/{id}")
    class GetById {
        @Test
        @DisplayName("should return 200 OK when entity is found")
        void shouldReturnEntity() throws Exception {
            // Given
            Integer id = 1;
            Customer domain = new Customer();
            CustomerResponseDto response = new CustomerResponseDto();

            when(getByIdUseCase.execute(id)).thenReturn(domain);
            when(mapper.toResponseDto(domain)).thenReturn(response);

            // When & Then
            mockMvc.perform(get("/api/v1/customers/{id}", id))
                    .andExpect(status().isOk());
        }
    }

    @Nested
    @DisplayName("GET /api/v1/customers")
    class GetAll {
        @Test
        @DisplayName("should return 200 OK and a list of entities")
        void shouldReturnListOfEntities() throws Exception {
            // Given
            Customer domain = new Customer();
            CustomerResponseDto response = new CustomerResponseDto();

            when(getAllUseCase.execute()).thenReturn(List.of(domain));
            when(mapper.toResponseDto(domain)).thenReturn(response);

            // When & Then
            mockMvc.perform(get("/api/v1/customers"))
                    .andExpect(status().isOk());
        }
    }

    @Nested
    @DisplayName("PUT /api/v1/customers/{id}")
    class Update {
        @Test
        @DisplayName("should return 200 OK and the updated entity")
        void shouldUpdateEntity() throws Exception {
            // Given
            Integer id = 1;
            CustomerRequestDto request = new CustomerRequestDto();
            Customer domain = new Customer();
            CustomerResponseDto response = new CustomerResponseDto();

            when(mapper.toDomain(any())).thenReturn(domain);
            when(updateUseCase.execute(eq(id), any())).thenReturn(domain);
            when(mapper.toResponseDto(domain)).thenReturn(response);

            // When & Then
            mockMvc.perform(put("/api/v1/customers/{id}", id)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isOk());
        }
    }

    @Nested
    @DisplayName("DELETE /api/v1/customers/{id}")
    class Delete {
        @Test
        @DisplayName("should return 204 No Content on successful deletion")
        void shouldDeleteEntity() throws Exception {
            // Given
            Integer id = 1;

            // When & Then
            mockMvc.perform(delete("/api/v1/customers/{id}", id))
                    .andExpect(status().isNoContent());

            verify(deleteUseCase).execute(id);
        }
    }
}