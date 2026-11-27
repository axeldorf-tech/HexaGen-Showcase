package com.axeldorf.showcase.infrastructure.adapter.in.web.exception;

import com.axeldorf.showcase.domain.exception.DomainException;
import com.axeldorf.showcase.domain.exception.ResourceNotFoundException;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final String ERROR_CODE_PROPERTY = "errorCode";
    private static final String TIMESTAMP_PROPERTY = "timestamp";
    private static final String ERRORS_PROPERTY = "errors";
    private static final String ERR_VALIDATION = "ERR_VALIDATION";
    private static final String ERR_INTERNAL_SERVER = "ERR_INTERNAL_SERVER";

    private final MessageSource messageSource;

    public GlobalExceptionHandler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail handleResourceNotFound(ResourceNotFoundException ex) {
        String detail = resolveMessage(ex.getErrorCode(), ex.getMessage());
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, detail);
        problemDetail.setTitle("Resource Not Found");
        if (ex.getErrorCode() != null && !ex.getErrorCode().isBlank()) {
            problemDetail.setProperty(ERROR_CODE_PROPERTY, ex.getErrorCode());
        }
        problemDetail.setProperty(TIMESTAMP_PROPERTY, Instant.now());
        return problemDetail;
    }

    @ExceptionHandler(DomainException.class)
    public ProblemDetail handleDomainException(DomainException ex) {
        String detail = resolveMessage(ex.getErrorCode(), ex.getMessage());
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, detail);
        problemDetail.setTitle("Domain Rule Violation");
        if (ex.getErrorCode() != null && !ex.getErrorCode().isBlank()) {
            problemDetail.setProperty(ERROR_CODE_PROPERTY, ex.getErrorCode());
        }
        problemDetail.setProperty(TIMESTAMP_PROPERTY, Instant.now());
        return problemDetail;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidationException(MethodArgumentNotValidException ex) {
        String detail = resolveMessage(ERR_VALIDATION, "Request validation failed");
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, detail);
        problemDetail.setTitle("Validation Failed");

        Map<String, String> fieldErrors = new LinkedHashMap<>();
        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            String message = fieldError.getDefaultMessage() != null
                    ? fieldError.getDefaultMessage()
                    : "Invalid value";
            fieldErrors.putIfAbsent(fieldError.getField(), message);
        }

        problemDetail.setProperty(ERRORS_PROPERTY, fieldErrors);
        problemDetail.setProperty(ERROR_CODE_PROPERTY, ERR_VALIDATION);
        problemDetail.setProperty(TIMESTAMP_PROPERTY, Instant.now());
        return problemDetail;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleGeneralException(Exception ex) {
        String detail = resolveMessage(ERR_INTERNAL_SERVER, "An unexpected internal error occurred");
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, detail);
        problemDetail.setTitle("Internal Server Error");
        problemDetail.setProperty(ERROR_CODE_PROPERTY, ERR_INTERNAL_SERVER);
        problemDetail.setProperty(TIMESTAMP_PROPERTY, Instant.now());
        return problemDetail;
    }

    private String resolveMessage(String errorCode, String defaultMessage) {
        if (errorCode != null && !errorCode.isBlank()) {
            return messageSource.getMessage(
                    errorCode,
                    null,
                    defaultMessage,
                    LocaleContextHolder.getLocale()
            );
        }
        return defaultMessage;
    }
}