package com.payment.domain.exception;

public class SameUserTransferException extends RuntimeException {

  public SameUserTransferException(final String message) {
    super(message);
  }
}
