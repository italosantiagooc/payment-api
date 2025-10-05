package com.payment.domain.exception;

public class MerchantCannotTransferException extends RuntimeException {

  public MerchantCannotTransferException(final String message) {
    super(message);
  }
}