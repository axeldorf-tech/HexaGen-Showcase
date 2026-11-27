package com.axeldorf.showcase.application.product.service;

import com.axeldorf.showcase.domain.model.Product;
import com.axeldorf.showcase.domain.port.ProductPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("GetAllProductUseCaseImpl Tests")
class GetAllProductUseCaseImplTest {

    @Mock
    private ProductPort port;

    @InjectMocks
    private GetAllProductUseCaseImpl getAllUseCase;

    @Nested
    @DisplayName("execute use case")
    class ExecuteUseCase {

        @Nested
        @DisplayName("when entities exist in repository")
        class WhenEntitiesExist {
            @Test
            @DisplayName("should return list of Products")
            void shouldReturnListOfEntities() {
                // Given
                Product entity = new Product();
                when(port.findAll()).thenReturn(List.of(entity));

                // When
                List<Product> result = getAllUseCase.execute();

                // Then
                assertThat(result).isNotEmpty().hasSize(1);
                verify(port, times(1)).findAll();
            }
        }

        @Nested
        @DisplayName("when repository is empty")
        class WhenRepositoryIsEmpty {
            @Test
            @DisplayName("should return empty list")
            void shouldReturnEmptyList() {
                // Given
                when(port.findAll()).thenReturn(Collections.emptyList());

                // When
                List<Product> result = getAllUseCase.execute();

                // Then
                assertThat(result).isEmpty();
                verify(port, times(1)).findAll();
            }
        }
    }
}