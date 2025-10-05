package com.payment.application.controller.data.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Schema(description = "Transfer request payload")
public class TransferRequest {

  @Schema(
      description = "Transfer amount",
      example = "100.00",
      minimum = "0.01",
      required = true
  )
  @NotNull(message = "Value is required")
  @DecimalMin(value = "0.01", message = "Value must be greater than zero")
  private BigDecimal value;

  @Schema(
      description = "Payer user ID (must be COMMON user type)",
      example = "1",
      required = true
  )
  @NotNull(message = "Payer is required")
  private Long payer;

  @Schema(
      description = "Payee user ID (can be COMMON or MERCHANT user type)",
      example = "6",
      required = true
  )
  @NotNull(message = "Payee is required")
  private Long payee;

  public BigDecimal getValue() {
    return value;
  }

  public void setValue(final BigDecimal value) {
    this.value = value;
  }

  public Long getPayer() {
    return payer;
  }

  public void setPayer(final Long payer) {
    this.payer = payer;
  }

  public Long getPayee() {
    return payee;
  }

  public void setPayee(final Long payee) {
    this.payee = payee;
  }
}
