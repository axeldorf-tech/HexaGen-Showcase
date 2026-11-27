package com.axeldorf.showcase.infrastructure.adapter.in.web.exception;

import com.axeldorf.showcase.domain.exception.ResourceNotFoundException;
import com.axeldorf.showcase.domain.exception.UndefinedEntityException;
import com.axeldorf.showcase.domain.exception.UndefinedIdException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.context.support.StaticMessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

import java.time.Instant;
import java.util.Locale;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit tests for {@link GlobalExceptionHandler} verifying RFC 7807 {@link ProblemDetail} responses.
 */
@DisplayName("GlobalExceptionHandler Tests")
class GlobalExceptionHandlerTest {

    private StaticMessageSource messageSource;
    private GlobalExceptionHandler exceptionHandler;

    @BeforeEach
    void setUp() {
        LocaleContextHolder.setLocale(Locale.ENGLISH);
        messageSource = new StaticMessageSource();
        exceptionHandler = new GlobalExceptionHandler(messageSource);
    }

    @AfterEach
    void tearDown() {
        LocaleContextHolder.resetLocaleContext();
    }

    @Nested
    @DisplayName("DomainException handling")
    class DomainExceptionHandling {

        @Test
        @DisplayName("should return 400 ProblemDetail with ERR_UNDEFINED_ENTITY for UndefinedEntityException")
        void shouldHandleUndefinedEntityException() {
            // Given
            UndefinedEntityException exception = new UndefinedEntityException("Order");

            // When
            ProblemDetail problemDetail = exceptionHandler.handleDomainException(exception);

            // Then
            assertThat(problemDetail.getStatus()).isEqualTo(HttpStatus.BAD_REQUEST.value());
            assertThat(problemDetail.getTitle()).isEqualTo("Domain Rule Violation");
            assertThat(problemDetail.getDetail()).isEqualTo(exception.getMessage());
            assertThat(problemDetail.getProperties())
                    .isNotNull()
                    .containsEntry("errorCode", "ERR_UNDEFINED_ENTITY")
                    .containsKey("timestamp");
            assertThat(problemDetail.getProperties().get("timestamp")).isInstanceOf(Instant.class);
        }

        @Test
        @DisplayName("should return 400 ProblemDetail with localized message and ERR_UNDEFINED_ID for UndefinedIdException")
        void shouldHandleUndefinedIdExceptionWithLocalizedMessage() {
            // Given
            String localizedMessage = "The entity identifier must not be null";
            messageSource.addMessage("ERR_UNDEFINED_ID", Locale.ENGLISH, localizedMessage);
            UndefinedIdException exception = new UndefinedIdException("Order");

            // When
            ProblemDetail problemDetail = exceptionHandler.handleDomainException(exception);

            // Then
            assertThat(problemDetail.getStatus()).isEqualTo(HttpStatus.BAD_REQUEST.value());
            assertThat(problemDetail.getTitle()).isEqualTo("Domain Rule Violation");
            assertThat(problemDetail.getDetail()).isEqualTo(localizedMessage);
            assertThat(problemDetail.getProperties())
                    .isNotNull()
                    .containsEntry("errorCode", "ERR_UNDEFINED_ID")
                    .containsKey("timestamp");
            assertThat(problemDetail.getProperties().get("timestamp")).isInstanceOf(Instant.class);
        }
    }

    @Nested
    @DisplayName("ResourceNotFoundException handling")
    class ResourceNotFoundHandling {

        @Test
        @DisplayName("should return 404 ProblemDetail for ResourceNotFoundException")
        void shouldHandleResourceNotFoundException() {
            // Given
            ResourceNotFoundException exception = new ResourceNotFoundException("Order", "42");

            // When
            ProblemDetail problemDetail = exceptionHandler.handleResourceNotFound(exception);

            // Then
            assertThat(problemDetail.getStatus()).isEqualTo(HttpStatus.NOT_FOUND.value());
            assertThat(problemDetail.getTitle()).isEqualTo("Resource Not Found");
            assertThat(problemDetail.getDetail()).isEqualTo(exception.getMessage());
            assertThat(problemDetail.getProperties())
                    .isNotNull()
                    .containsEntry("errorCode", exception.getErrorCode())
                    .containsKey("timestamp");
            assertThat(problemDetail.getProperties().get("timestamp")).isInstanceOf(Instant.class);
        }
    }

    @Nested
    @DisplayName("Generic Exception handling")
    class GenericExceptionHandling {

        @Test
        @DisplayName("should return 500 ProblemDetail with ERR_INTERNAL_SERVER without leaking internal details")
        void shouldHandleGenericRuntimeException() {
            // Given
            RuntimeException exception = new RuntimeException("Sensitive internal database failure");

            // When
            ProblemDetail problemDetail = exceptionHandler.handleGeneralException(exception);

            // Then
            assertThat(problemDetail.getStatus()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR.value());
            assertThat(problemDetail.getTitle()).isEqualTo("Internal Server Error");
            assertThat(problemDetail.getDetail())
                    .isEqualTo("An unexpected internal error occurred")
                    .doesNotContain("Sensitive internal database failure");
            assertThat(problemDetail.getProperties())
                    .isNotNull()
                    .containsEntry("errorCode", "ERR_INTERNAL_SERVER")
                    .containsKey("timestamp");
            assertThat(problemDetail.getProperties().get("timestamp")).isInstanceOf(Instant.class);
        }
    }
}