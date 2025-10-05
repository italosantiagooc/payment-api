package com.payment.domain.data.model.wallet;

import com.payment.domain.data.model.ModelBusiness;
import com.payment.domain.exception.InsufficientBalanceException;
import com.payment.domain.valueobject.Money;

public class Wallet extends ModelBusiness {

  private Long id;
  private Long userId;
  private Money balance;

  public Wallet(final Long id, final Long userId, final Money balance) {
    this.id = id;
    this.userId = userId;
    this.balance = balance;
  }

  public void validateSufficientBalance(final Money amount) {
    if (this.balance.isLessThan(amount)) {
      throw new InsufficientBalanceException(
          String.format("Insufficient balance. Available: %s, Required: %s",
              this.balance.getAmount(), amount.getAmount())
      );
    }
  }

  public void debit(final Money amount) {
    validateSufficientBalance(amount);
    this.balance = this.balance.subtract(amount);
  }

  public void credit(final Money amount) {
    this.balance = this.balance.add(amount);
  }

  public Long getId() {
    return id;
  }

  public void setId(final Long id) {
    this.id = id;
  }

  public Long getUserId() {
    return userId;
  }

  public void setUserId(final Long userId) {
    this.userId = userId;
  }

  public Money getBalance() {
    return balance;
  }

  public void setBalance(final Money balance) {
    this.balance = balance;
  }
}
