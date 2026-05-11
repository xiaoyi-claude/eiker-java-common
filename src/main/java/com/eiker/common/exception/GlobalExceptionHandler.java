package com.eiker.common.exception;

import com.eiker.common.model.R;
import com.eiker.common.model.ResultCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

/**
 * Centralized REST exception handler that converts exceptions into {@link R} responses.
 * Auto-registered by {@code EikerCommonAutoConfiguration} when Spring Web is on the classpath.
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handle domain/business exceptions thrown by service code.
     *
     * @param e the caught exception
     * @return R carrying the exception's code and message
     */
    @ExceptionHandler(EikerException.class)
    public R<Void> handleEikerException(EikerException e) {
        log.warn("Business exception: code={}, msg={}", e.getCode(), e.getMessage());
        return R.fail(e.getCode(), e.getMessage());
    }

    /**
     * Handle JSR-303 / Jakarta Validation failures from {@code @Valid} annotations.
     *
     * @param e the validation exception
     * @return R with HTTP 400 and concatenated field error messages
     */
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public R<Void> handleValidationException(MethodArgumentNotValidException e) {
        String msg = e.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining("; "));
        log.warn("Validation failed: {}", msg);
        return R.fail(ResultCode.BAD_REQUEST.getCode(), msg);
    }

    /**
     * Fallback handler for any unhandled exception.
     *
     * @param e the unexpected exception
     * @return R with HTTP 500 and a generic message
     */
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    public R<Void> handleException(Exception e) {
        log.error("Unexpected error", e);
        return R.fail(ResultCode.SERVER_ERROR);
    }
}
