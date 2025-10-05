package com.payment.domain.valueobject;

import java.util.Objects;

public class DocumentNumber {

  private final String value;

  public DocumentNumber(final String value) {
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException("Document number cannot be null or blank");
    }
    this.value = value.replaceAll("[^0-9]", "");
    validate();
  }

  private void validate() {
    if (this.value.length() != 11 && this.value.length() != 14) {
      throw new IllegalArgumentException("Document must be CPF (11 digits) or CNPJ (14 digits)");
    }
  }

  public static DocumentNumber of(final String value) {
    return new DocumentNumber(value);
  }

  public boolean isCPF() {
    return this.value.length() == 11;
  }

  public boolean isCNPJ() {
    return this.value.length() == 14;
  }

  public String getValue() {
    return value;
  }

  @Override
  public boolean equals(final Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    final DocumentNumber that = (DocumentNumber) o;
    return Objects.equals(value, that.value);
  }

  @Override
  public int hashCode() {
    return Objects.hash(value);
  }

  @Override
  public String toString() {
    return value;
  }
}
