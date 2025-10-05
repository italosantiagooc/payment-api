package com.payment.domain.exception;

public class UnauthorizedTransferException extends RuntimeException {

  public UnauthorizedTransferException(final String message) {
    super(message);
  }
}