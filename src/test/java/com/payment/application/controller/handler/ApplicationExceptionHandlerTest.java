package com.payment.application.controller.handler;

import com.payment.domain.exception.InsufficientBalanceException;
import com.payment.domain.exception.MerchantCannotTransferException;
import com.payment.domain.exception.SameUserTransferException;
import com.payment.domain.exception.UnauthorizedTransferException;
import com.payment.domain.exception.UserNotFoundException;
import com.payment.domain.exception.WalletNotFoundException;
import feign.FeignException;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Path;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("ApplicationExceptionHandler Tests")
class ApplicationExceptionHandlerTest {

    private ApplicationExceptionHandler handler;

    @BeforeEach
    void setUp() {
        handler = new ApplicationExceptionHandler();
    }

    @Test
    @DisplayName("Should handle ConstraintViolationException")
    void shouldHandleConstraintViolationException() {
        ConstraintViolation<?> violation = mock(ConstraintViolation.class);
        Path propertyPath = mock(Path.class);
        when(violation.getMessage()).thenReturn("Field cannot be null");
        when(violation.getPropertyPath()).thenReturn(propertyPath);
        when(propertyPath.toString()).thenReturn("fieldName");
        
        Set<ConstraintViolation<?>> violations = Set.of(violation);
        ConstraintViolationException exception = new ConstraintViolationException(violations);

        ResponseEntity<ResponseMessage> response = handler.handleConstraintViolationException(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().errors().size());
        assertEquals("VALIDATION_ERROR", response.getBody().errors().get(0).code());
    }

    @Test
    @DisplayName("Should handle MethodArgumentNotValidException")
    void shouldHandleMethodArgumentNotValidException() {
        BindingResult bindingResult = mock(BindingResult.class);
        FieldError fieldError = new FieldError("objectName", "fieldName", "Field cannot be null");
        when(bindingResult.getFieldErrors()).thenReturn(List.of(fieldError));
        
        MethodArgumentNotValidException exception = new MethodArgumentNotValidException(null, bindingResult);

        ResponseEntity<ResponseMessage> response = handler.handleMethodArgumentNotValidException(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().errors().size());
        assertEquals("VALIDATION_ERROR", response.getBody().errors().get(0).code());
    }

    @Test
    @DisplayName("Should handle UserNotFoundException")
    void shouldHandleUserNotFoundException() {
        UserNotFoundException exception = new UserNotFoundException("User not found");

        ResponseEntity<ResponseMessage> response = handler.handleUserNotFoundException(exception);
        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().errors().size());
        assertEquals("USER_NOT_FOUND", response.getBody().errors().get(0).code());
        assertEquals("User not found", response.getBody().errors().get(0).message());
    }

    @Test
    @DisplayName("Should handle WalletNotFoundException")
    void shouldHandleWalletNotFoundException() {
        WalletNotFoundException exception = new WalletNotFoundException("Wallet not found");

        ResponseEntity<ResponseMessage> response = handler.handleWalletNotFoundException(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().errors().size());
        assertEquals("WALLET_NOT_FOUND", response.getBody().errors().get(0).code());
        assertEquals("Wallet not found", response.getBody().errors().get(0).message());
    }

    @Test
    @DisplayName("Should handle MerchantCannotTransferException")
    void shouldHandleMerchantCannotTransferException() {
        MerchantCannotTransferException exception = new MerchantCannotTransferException("Merchant cannot transfer");

        ResponseEntity<ResponseMessage> response = handler.handleMerchantCannotTransferException(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().errors().size());
        assertEquals("MERCHANT_CANNOT_TRANSFER", response.getBody().errors().get(0).code());
        assertEquals("Merchant cannot transfer", response.getBody().errors().get(0).message());
    }

    @Test
    @DisplayName("Should handle InsufficientBalanceException")
    void shouldHandleInsufficientBalanceException() {
        InsufficientBalanceException exception = new InsufficientBalanceException("Insufficient balance");

        ResponseEntity<ResponseMessage> response = handler.handleInsufficientBalanceException(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().errors().size());
        assertEquals("INSUFFICIENT_BALANCE", response.getBody().errors().get(0).code());
        assertEquals("Insufficient balance", response.getBody().errors().get(0).message());
    }

    @Test
    @DisplayName("Should handle SameUserTransferException")
    void shouldHandleSameUserTransferException() {
        SameUserTransferException exception = new SameUserTransferException("Same user transfer");

        ResponseEntity<ResponseMessage> response = handler.handleSameUserTransferException(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().errors().size());
        assertEquals("SAME_USER_TRANSFER", response.getBody().errors().get(0).code());
        assertEquals("Same user transfer", response.getBody().errors().get(0).message());
    }

    @Test
    @DisplayName("Should handle UnauthorizedTransferException")
    void shouldHandleUnauthorizedTransferException() {
        UnauthorizedTransferException exception = new UnauthorizedTransferException("Unauthorized transfer");

        ResponseEntity<ResponseMessage> response = handler.handleUnauthorizedTransferException(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.FORBIDDEN, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().errors().size());
        assertEquals("TRANSFER_NOT_AUTHORIZED", response.getBody().errors().get(0).code());
        assertEquals("Unauthorized transfer", response.getBody().errors().get(0).message());
    }

    @Test
    @DisplayName("Should handle FeignException and return BAD_GATEWAY")
    void shouldHandleFeignException() throws Exception {
        FeignException exception = mock(FeignException.class);
        when(exception.toString()).thenReturn("FeignException: Service unavailable");

        Logger mockLogger = mock(Logger.class);
        Field loggerField = ApplicationExceptionHandler.class.getDeclaredField("logger");
        loggerField.setAccessible(true);
        loggerField.set(handler, mockLogger);

        ResponseEntity<ResponseMessage> response = handler.handleFeignException(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_GATEWAY, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().errors().size());
        assertEquals("INTEGRATION_ERROR", response.getBody().errors().get(0).code());
        assertEquals("Integration error", response.getBody().errors().get(0).message());

        verify(mockLogger, times(1)).error(exception.toString());
    }

    @Test
    @DisplayName("Should handle empty constraint violations")
    void shouldHandleEmpty_ConstraintViolations() {
        Set<ConstraintViolation<?>> emptyViolations = Collections.emptySet();
        ConstraintViolationException exception = new ConstraintViolationException(emptyViolations);

        ResponseEntity<ResponseMessage> response = handler.handleConstraintViolationException(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().errors().isEmpty());
    }

    @Test
    @DisplayName("Should handle multiple field errors")
    void shouldHandleMultiple_FieldErrors() {
        BindingResult bindingResult = mock(BindingResult.class);
        FieldError fieldError1 = new FieldError("objectName", "field1", "Field1 error");
        FieldError fieldError2 = new FieldError("objectName", "field2", "Field2 error");
        when(bindingResult.getFieldErrors()).thenReturn(List.of(fieldError1, fieldError2));
        
        MethodArgumentNotValidException exception = new MethodArgumentNotValidException(null, bindingResult);

        ResponseEntity<ResponseMessage> response = handler.handleMethodArgumentNotValidException(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().errors().size());
    }
}
