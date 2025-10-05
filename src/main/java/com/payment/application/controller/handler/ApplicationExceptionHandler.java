package com.payment.application.controller.handler;

import static java.text.MessageFormat.format;
import static org.springframework.http.ResponseEntity.badRequest;
import static org.springframework.http.ResponseEntity.status;

import com.payment.domain.exception.InsufficientBalanceException;
import com.payment.domain.exception.MerchantCannotTransferException;
import com.payment.domain.exception.SameUserTransferException;
import com.payment.domain.exception.UnauthorizedTransferException;
import com.payment.domain.exception.UserNotFoundException;
import com.payment.domain.exception.WalletNotFoundException;
import feign.FeignException;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ApplicationExceptionHandler {

  @Autowired
  private Logger logger;

  @ExceptionHandler(ConstraintViolationException.class)
  public ResponseEntity<ResponseMessage> handleConstraintViolationException(
      final ConstraintViolationException exception) {
    final Set<ConstraintViolation<?>> constraintViolations = exception.getConstraintViolations();
    final List<ResponseError> responseErrors = new ArrayList<>();
    constraintViolations.forEach(c -> {
      final String message = format("{0} {1}", c.getPropertyPath(), c.getMessage());
      responseErrors.add(new ResponseError("VALIDATION_ERROR", message));
    });
    return badRequest().body(new ResponseMessage(responseErrors));
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ResponseMessage> handleMethodArgumentNotValidException(
      final MethodArgumentNotValidException exception) {
    final List<ResponseError> responseErrors = new ArrayList<>();
    exception.getBindingResult().getFieldErrors().forEach(error -> {
      final String message = format("{0} {1}", error.getField(), error.getDefaultMessage());
      responseErrors.add(new ResponseError("VALIDATION_ERROR", message));
    });
    return badRequest().body(new ResponseMessage(responseErrors));
  }

  @ExceptionHandler(UserNotFoundException.class)
  public ResponseEntity<ResponseMessage> handleUserNotFoundException(final UserNotFoundException exception) {
    return status(HttpStatus.NOT_FOUND).body(buildMessages("USER_NOT_FOUND", exception.getMessage()));
  }

  @ExceptionHandler(WalletNotFoundException.class)
  public ResponseEntity<ResponseMessage> handleWalletNotFoundException(final WalletNotFoundException exception) {
    return status(HttpStatus.NOT_FOUND).body(buildMessages("WALLET_NOT_FOUND", exception.getMessage()));
  }

  @ExceptionHandler(MerchantCannotTransferException.class)
  public ResponseEntity<ResponseMessage> handleMerchantCannotTransferException(
      final MerchantCannotTransferException exception) {
    return status(HttpStatus.UNPROCESSABLE_ENTITY).body(buildMessages("MERCHANT_CANNOT_TRANSFER", exception.getMessage()));
  }

  @ExceptionHandler(InsufficientBalanceException.class)
  public ResponseEntity<ResponseMessage> handleInsufficientBalanceException(
      final InsufficientBalanceException exception) {
    return status(HttpStatus.UNPROCESSABLE_ENTITY).body(buildMessages("INSUFFICIENT_BALANCE", exception.getMessage()));
  }

  @ExceptionHandler(SameUserTransferException.class)
  public ResponseEntity<ResponseMessage> handleSameUserTransferException(
      final SameUserTransferException exception) {
    return status(HttpStatus.UNPROCESSABLE_ENTITY).body(buildMessages("SAME_USER_TRANSFER", exception.getMessage()));
  }

  @ExceptionHandler(UnauthorizedTransferException.class)
  public ResponseEntity<ResponseMessage> handleUnauthorizedTransferException(
      final UnauthorizedTransferException exception) {
    return status(HttpStatus.FORBIDDEN).body(buildMessages("TRANSFER_NOT_AUTHORIZED", exception.getMessage()));
  }

  @ExceptionHandler(FeignException.class)
  public ResponseEntity<ResponseMessage> handleFeignException(final FeignException exception) {
    logger.error(exception.toString());
    return status(HttpStatus.BAD_GATEWAY).body(buildMessages("INTEGRATION_ERROR", "Integration error"));
  }

  private ResponseMessage buildMessages(final String code, final String message) {
    final List<ResponseError> responseErrors = new ArrayList<>();
    responseErrors.add(new ResponseError(code, message));
    return new ResponseMessage(responseErrors);
  }
}