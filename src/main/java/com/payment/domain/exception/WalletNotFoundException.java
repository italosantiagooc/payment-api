package com.payment.domain.exception;

public class WalletNotFoundException extends RuntimeException {

  public WalletNotFoundException(final String message) {
    super(message);
  }
}