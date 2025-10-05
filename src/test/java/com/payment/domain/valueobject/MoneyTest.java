package com.payment.domain.valueobject;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Money Value Object Tests")
class MoneyTest {

    @Test
    @DisplayName("Should create money with valid amount")
    void shouldCreateMoney_WithValidAmount() {
        BigDecimal amount = new BigDecimal("100.50");

        Money money = new Money(amount);

        assertNotNull(money);
        assertEquals(amount, money.getAmount());
    }

    @Test
    @DisplayName("Should create money with zero amount")
    void shouldCreateMoney_WithZeroAmount() {
        BigDecimal zeroAmount = BigDecimal.ZERO;

        Money money = new Money(zeroAmount);

        assertNotNull(money);
        assertEquals(BigDecimal.ZERO, money.getAmount());
    }

    @Test
    @DisplayName("Should create money using factory method")
    void shouldCreateMoney_UsingFactoryMethod() {
        BigDecimal amount = new BigDecimal("250.75");

        Money money = Money.of(amount);

        assertNotNull(money);
        assertEquals(amount, money.getAmount());
    }

    @Test
    @DisplayName("Should throw exception when amount is null")
    void shouldThrowException_WhenAmountIsNull() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new Money(null)
        );
        assertEquals("Amount cannot be null", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception when amount is negative")
    void shouldThrowException_WhenAmountIsNegative() {
        BigDecimal negativeAmount = new BigDecimal("-10.50");

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new Money(negativeAmount)
        );
        assertEquals("Amount cannot be negative", exception.getMessage());
    }

    @Test
    @DisplayName("Should add two money amounts correctly")
    void shouldAddTwoMoney_AmountsCorrectly() {
        Money money1 = new Money(new BigDecimal("100.50"));
        Money money2 = new Money(new BigDecimal("50.25"));

        Money result = money1.add(money2);

        assertEquals(new BigDecimal("150.75"), result.getAmount());
    }

    @Test
    @DisplayName("Should add money with zero amount")
    void shouldAddMoney_WithZeroAmount() {
        Money money1 = new Money(new BigDecimal("100.00"));
        Money money2 = new Money(BigDecimal.ZERO);

        Money result = money1.add(money2);

        assertEquals(new BigDecimal("100.00"), result.getAmount());
    }

    @Test
    @DisplayName("Should subtract two money amounts correctly")
    void shouldSubtractTwoMoney_AmountsCorrectly() {
        Money money1 = new Money(new BigDecimal("100.50"));
        Money money2 = new Money(new BigDecimal("25.25"));

        Money result = money1.subtract(money2);

        assertEquals(new BigDecimal("75.25"), result.getAmount());
    }

    @Test
    @DisplayName("Should subtract money resulting in zero")
    void shouldSubtractMoney_ResultingInZero() {
        Money money1 = new Money(new BigDecimal("50.00"));
        Money money2 = new Money(new BigDecimal("50.00"));

        Money result = money1.subtract(money2);

        assertEquals(0, result.getAmount().compareTo(BigDecimal.ZERO));
    }

    @Test
    @DisplayName("Should return true when money is greater than other")
    void shouldReturnTrue_WhenMoneyIsGreaterThanOther() {
        Money money1 = new Money(new BigDecimal("100.00"));
        Money money2 = new Money(new BigDecimal("50.00"));

        boolean result = money1.isGreaterThan(money2);

        assertTrue(result);
    }

    @Test
    @DisplayName("Should return false when money is not greater than other")
    void shouldReturnFalse_WhenMoneyIsNotGreaterThanOther() {
        Money money1 = new Money(new BigDecimal("50.00"));
        Money money2 = new Money(new BigDecimal("100.00"));

        boolean result = money1.isGreaterThan(money2);

        assertFalse(result);
    }

    @Test
    @DisplayName("Should return false when money is equal to other for greater than")
    void shouldReturnFalse_WhenMoneyIsEqualToOther_ForGreaterThan() {
        Money money1 = new Money(new BigDecimal("50.00"));
        Money money2 = new Money(new BigDecimal("50.00"));

        boolean result = money1.isGreaterThan(money2);

        assertFalse(result);
    }

    @Test
    @DisplayName("Should return true when money is greater than or equal to other")
    void shouldReturnTrue_WhenMoneyIsGreaterThanOrEqualToOther() {
        Money money1 = new Money(new BigDecimal("100.00"));
        Money money2 = new Money(new BigDecimal("100.00"));

        boolean result = money1.isGreaterThanOrEqual(money2);

        assertTrue(result);
    }

    @Test
    @DisplayName("Should return true when money is greater than or equal to smaller amount")
    void shouldReturnTrue_WhenMoneyIsGreaterThanOrEqualToSmallerAmount() {
        Money money1 = new Money(new BigDecimal("100.00"));
        Money money2 = new Money(new BigDecimal("50.00"));

        boolean result = money1.isGreaterThanOrEqual(money2);

        assertTrue(result);
    }

    @Test
    @DisplayName("Should return false when money is not greater than or equal to other")
    void shouldReturnFalse_WhenMoneyIsNotGreaterThanOrEqualToOther() {
        Money money1 = new Money(new BigDecimal("50.00"));
        Money money2 = new Money(new BigDecimal("100.00"));

        boolean result = money1.isGreaterThanOrEqual(money2);

        assertFalse(result);
    }

    @Test
    @DisplayName("Should return true when money is less than other")
    void shouldReturnTrue_WhenMoneyIsLessThanOther() {
        Money money1 = new Money(new BigDecimal("50.00"));
        Money money2 = new Money(new BigDecimal("100.00"));

        boolean result = money1.isLessThan(money2);

        assertTrue(result);
    }

    @Test
    @DisplayName("Should return false when money is not less than other")
    void shouldReturnFalse_WhenMoneyIsNotLessThanOther() {
        Money money1 = new Money(new BigDecimal("100.00"));
        Money money2 = new Money(new BigDecimal("50.00"));

        boolean result = money1.isLessThan(money2);

        assertFalse(result);
    }

    @Test
    @DisplayName("Should return false when money is equal to other for less than")
    void shouldReturnFalse_WhenMoneyIsEqualToOther_ForLessThan() {
        Money money1 = new Money(new BigDecimal("50.00"));
        Money money2 = new Money(new BigDecimal("50.00"));

        boolean result = money1.isLessThan(money2);

        assertFalse(result);
    }

    @Test
    @DisplayName("Should be equal when money amounts are same")
    void shouldBeEqual_WhenMoneyAmountsAreSame() {
        Money money1 = new Money(new BigDecimal("100.50"));
        Money money2 = new Money(new BigDecimal("100.50"));

        assertEquals(money1, money2);
        assertEquals(money1.hashCode(), money2.hashCode());
    }

    @Test
    @DisplayName("Should not be equal when money amounts are different")
    void shouldNotBeEqual_WhenMoneyAmountsAreDifferent() {
        Money money1 = new Money(new BigDecimal("100.50"));
        Money money2 = new Money(new BigDecimal("200.75"));

        assertNotEquals(money1, money2);
    }

    @Test
    @DisplayName("Should not be equal to null")
    void shouldNotBeEqual_ToNull() {
        Money money = new Money(new BigDecimal("100.00"));

        assertNotEquals(money, null);
    }

    @Test
    @DisplayName("Should not be equal to different type")
    void shouldNotBeEqual_ToDifferentType() {
        Money money = new Money(new BigDecimal("100.00"));
        String string = "100.00";

        assertNotEquals(money, string);
    }

    @Test
    @DisplayName("Should return correct string representation")
    void shouldReturnCorrect_StringRepresentation() {
        Money money = new Money(new BigDecimal("123.45"));

        String result = money.toString();

        assertEquals("123.45", result);
    }

    @Test
    @DisplayName("Should handle precision correctly in calculations")
    void shouldHandlePrecision_CorrectlyInCalculations() {
        Money money1 = new Money(new BigDecimal("0.10"));
        Money money2 = new Money(new BigDecimal("0.20"));

        Money result = money1.add(money2);

        assertEquals(new BigDecimal("0.30"), result.getAmount());
    }

    @Test
    @DisplayName("Should handle large amounts correctly")
    void shouldHandleLargeAmounts_Correctly() {
        Money money1 = new Money(new BigDecimal("999999.99"));
        Money money2 = new Money(new BigDecimal("0.01"));

        Money result = money1.add(money2);

        assertEquals(new BigDecimal("1000000.00"), result.getAmount());
    }
}
