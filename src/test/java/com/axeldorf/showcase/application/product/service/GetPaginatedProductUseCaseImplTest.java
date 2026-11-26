package com.axeldorf.showcase.application.product.service;

import com.axeldorf.showcase.domain.model.Product;
import com.axeldorf.showcase.domain.port.ProductPort;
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
@DisplayName("GetPaginatedProductUseCaseImpl Tests")
class GetPaginatedProductUseCaseImplTest {

    @Mock
    private ProductPort port;

    @InjectMocks
    private GetPaginatedProductUseCaseImpl getAllUseCase;

    @Nested
    @DisplayName("execute use case")
    class ExecuteUseCase {

        @Nested
        @DisplayName("when entities exist in repository")
        class WhenEntitiesExist {
            @Test
            @DisplayName("should return paginated list of Products")
            void shouldReturnPaginatedListOfEntities() {
                // Given
                Product entity = new Product();
                PaginationCommand command = new PaginationCommand(0, 10, "id", "asc");
                PageResult<Product> page = new PageResult<>(List.of(entity), 0, 10, 1L, 1, true);

                when(port.findAll(command)).thenReturn(page);

                // When
                PageResult<Product> result = getAllUseCase.execute(command);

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
                PageResult<Product> emptyPage = new PageResult<>(List.of(), 0, 10, 0L, 0, true);

                when(port.findAll(command)).thenReturn(emptyPage);

                // When
                PageResult<Product> result = getAllUseCase.execute(command);

                // Then
                assertThat(result).isNotNull();
                assertThat(result.content()).isEmpty();
                verify(port, times(1)).findAll(command);
            }
        }
    }
}