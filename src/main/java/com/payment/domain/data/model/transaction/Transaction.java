package com.payment.domain.data.model.transaction;

import com.payment.domain.data.model.ModelBusiness;
import com.payment.domain.data.model.user.User;
import com.payment.domain.exception.SameUserTransferException;
import com.payment.domain.valueobject.Money;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction extends ModelBusiness {

  private Long id;
  private Long payerId;
  private Long payeeId;
  private Money amount;
  private LocalDateTime transactionDate;
  private TransactionStatus status;

  private Transaction(final Long payerId, final Long payeeId, final Money amount, final TransactionStatus status) {
    validateAmount(amount);
    validateDifferentUsers(payerId, payeeId);

    this.payerId = payerId;
    this.payeeId = payeeId;
    this.amount = amount;
    this.transactionDate = LocalDateTime.now();
    this.status = status;
  }

  public static Transaction createTransactionWithSuccess(final User payer, final User payee, final Money amount) {
    return new Transaction(payer.getId(), payee.getId(), amount, TransactionStatus.COMPLETED);
  }

  public static Transaction createTransactionWithFailed(final User payer, final User payee, final Money amount) {
    return new Transaction(payer.getId(), payee.getId(), amount, TransactionStatus.FAILED);
  }

  private void validateAmount(final Money amount) {
    if (amount == null || amount.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalArgumentException("Transaction amount must be greater than zero");
    }
  }

  private void validateDifferentUsers(final Long payerId, final Long payeeId) {
    if (payerId == null || payeeId == null) {
      throw new IllegalArgumentException("Payer and payee must be informed");
    }
    if (payerId.equals(payeeId)) {
      throw new SameUserTransferException("Payer and payee must be different users");
    }
  }

  public Long getId() {
    return id;
  }

  public void setId(final Long id) {
    this.id = id;
  }

  public Long getPayerId() {
    return payerId;
  }

  public void setPayerId(final Long payerId) {
    this.payerId = payerId;
  }

  public Long getPayeeId() {
    return payeeId;
  }

  public void setPayeeId(final Long payeeId) {
    this.payeeId = payeeId;
  }

  public Money getAmount() {
    return amount;
  }

  public void setAmount(final Money amount) {
    this.amount = amount;
  }

  public LocalDateTime getTransactionDate() {
    return transactionDate;
  }

  public void setTransactionDate(final LocalDateTime transactionDate) {
    this.transactionDate = transactionDate;
  }

  public TransactionStatus getStatus() {
    return status;
  }

  public void setStatus(final TransactionStatus status) {
    this.status = status;
  }
}