package com.payment.domain.valueobject;

import java.math.BigDecimal;
import java.util.Objects;

public class Money {

  private final BigDecimal amount;

  public Money(final BigDecimal amount) {
    if (amount == null) {
      throw new IllegalArgumentException("Amount cannot be null");
    }
    if (amount.compareTo(BigDecimal.ZERO) < 0) {
      throw new IllegalArgumentException("Amount cannot be negative");
    }
    this.amount = amount;
  }

  public static Money of(final BigDecimal amount) {
    return new Money(amount);
  }

  public Money add(final Money other) {
    return new Money(this.amount.add(other.amount));
  }

  public Money subtract(final Money other) {
    return new Money(this.amount.subtract(other.amount));
  }

  public boolean isGreaterThan(final Money other) {
    return this.amount.compareTo(other.amount) > 0;
  }

  public boolean isGreaterThanOrEqual(final Money other) {
    return this.amount.compareTo(other.amount) >= 0;
  }

  public boolean isLessThan(final Money other) {
    return this.amount.compareTo(other.amount) < 0;
  }

  public BigDecimal getAmount() {
    return amount;
  }

  @Override
  public boolean equals(final Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    final Money money = (Money) o;
    return Objects.equals(amount, money.amount);
  }

  @Override
  public int hashCode() {
    return Objects.hash(amount);
  }

  @Override
  public String toString() {
    return amount.toString();
  }
}
