package com.axeldorf.showcase.application.customer.service;

import com.axeldorf.showcase.domain.model.Customer;
import com.axeldorf.showcase.domain.port.CustomerPort;
import com.axeldorf.showcase.application.common.PaginationCommand;
import com.axeldorf.showcase.domain.common.PageResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("GetPaginatedCustomerUseCaseImpl Tests")
class GetPaginatedCustomerUseCaseImplTest {

    @Mock
    private CustomerPort port;

    @InjectMocks
    private GetPaginatedCustomerUseCaseImpl getAllUseCase;

    @Nested
    @DisplayName("execute use case")
    class ExecuteUseCase {

        @Nested
        @DisplayName("when entities exist in repository")
        class WhenEntitiesExist {
            @Test
            @DisplayName("should return paginated list of Customers")
            void shouldReturnPaginatedListOfEntities() {
                // Given
                Customer entity = new Customer();
                PaginationCommand command = new PaginationCommand(0, 10, "id", "asc");
                PageResult<Customer> page = new PageResult<>(List.of(entity), 0, 10, 1L, 1, true);

                when(port.findAll(command)).thenReturn(page);

                // When
                PageResult<Customer> result = getAllUseCase.execute(command);

                // Then
                assertThat(result).isNotNull();
                assertThat(result.content()).isNotEmpty().hasSize(1);
                verify(port, times(1)).findAll(command);
            }
        }

        @Nested
        @DisplayName("when repository is empty")
        class WhenRepositoryIsEmpty {
            @Test
            @DisplayName("should return empty page")
            void shouldReturnEmptyPage() {
                // Given
                PaginationCommand command = new PaginationCommand(0, 10, "id", "asc");
                PageResult<Customer> emptyPage = new PageResult<>(List.of(), 0, 10, 0L, 0, true);

                when(port.findAll(command)).thenReturn(emptyPage);

                // When
                PageResult<Customer> result = getAllUseCase.execute(command);

                // Then
                assertThat(result).isNotNull();
                assertThat(result.content()).isEmpty();
                verify(port, times(1)).findAll(command);
            }
        }
    }
}