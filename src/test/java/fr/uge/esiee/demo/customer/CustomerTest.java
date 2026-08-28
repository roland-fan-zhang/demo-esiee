package fr.uge.esiee.demo.customer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class CustomerTest {

  private static Customer customerWith(BigDecimal monthlyIncome, BigDecimal monthlyDebtPayments) {
    return new Customer("10000000001", "Martin", "Claire", LocalDate.of(1988, 3, 14),
        monthlyIncome, monthlyDebtPayments, new BigDecimal("8500.00"), false);
  }

  @Nested
  @DisplayName("constructor and getters")
  class Accessors {

    @Test
    void exposesTheGivenValues() {
      var customer = new Customer("10000000004", "Lefevre", "Sonia", LocalDate.of(1983, 1, 19),
          new BigDecimal("1750.00"), new BigDecimal("610.00"), new BigDecimal("12900.00"), true);

      assertEquals("10000000004", customer.getId());
      assertEquals("Lefevre", customer.getLastName());
      assertEquals("Sonia", customer.getFirstName());
      assertEquals(LocalDate.of(1983, 1, 19), customer.getBirthDate());
      assertEquals(new BigDecimal("1750.00"), customer.getMonthlyIncome());
      assertEquals(new BigDecimal("610.00"), customer.getMonthlyDebtPayments());
      assertEquals(new BigDecimal("12900.00"), customer.getOutstandingDebt());
      assertTrue(customer.isCreditIncidentRegistered());
    }
  }

  @Nested
  @DisplayName("getDebtRatio")
  class DebtRatio {

    @Test
    void computesTheRatioWithFourDecimals() {
      var customer = customerWith(new BigDecimal("3200.00"), new BigDecimal("400.00"));

      assertEquals(new BigDecimal("0.1250"), customer.getDebtRatio());
    }

    @Test
    void roundsToTheNearestValue() {
      // 843 / 2450 = 0.344081... -> 0.3441
      var customer = customerWith(new BigDecimal("2450.00"), new BigDecimal("843.00"));

      assertEquals(new BigDecimal("0.3441"), customer.getDebtRatio());
    }

    @Test
    void roundsHalfUp() {
      // 0.00005 / 1 -> 0.0001
      var customer = customerWith(BigDecimal.ONE, new BigDecimal("0.00005"));

      assertEquals(new BigDecimal("0.0001"), customer.getDebtRatio());
    }

    @Test
    void returnsARatioAboveOneWhenPaymentsExceedIncome() {
      var customer = customerWith(new BigDecimal("1000.00"), new BigDecimal("1500.00"));

      assertEquals(new BigDecimal("1.5000"), customer.getDebtRatio());
    }

    @Test
    void returnsZeroWhenThereIsNoDebtPayment() {
      var customer = customerWith(new BigDecimal("2100.00"), BigDecimal.ZERO);

      assertEquals(new BigDecimal("0.0000"), customer.getDebtRatio());
    }

    @Test
    void returnsNullWhenIncomeIsMissing() {
      var customer = customerWith(null, new BigDecimal("400.00"));

      assertNull(customer.getDebtRatio());
    }

    @Test
    void returnsNullWhenDebtPaymentsAreMissing() {
      var customer = customerWith(new BigDecimal("3200.00"), null);

      assertNull(customer.getDebtRatio());
    }

    @Test
    void returnsNullWhenIncomeIsZeroToAvoidDivisionByZero() {
      var customer = customerWith(new BigDecimal("0.00"), new BigDecimal("400.00"));

      assertNull(customer.getDebtRatio());
    }
  }
}
