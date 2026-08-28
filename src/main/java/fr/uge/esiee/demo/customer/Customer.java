package fr.uge.esiee.demo.customer;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

@Entity
public class Customer {

  @Id
  private String id;

  private String lastName;

  private String firstName;

  private LocalDate birthDate;

  @Column(precision = 12, scale = 2)
  private BigDecimal monthlyIncome;

  @Column(precision = 12, scale = 2)
  private BigDecimal monthlyDebtPayments;

  @Column(precision = 12, scale = 2)
  private BigDecimal outstandingDebt;

  private boolean creditIncidentRegistered;

  protected Customer() {
  }

  public Customer(String id, String lastName, String firstName, LocalDate birthDate,
      BigDecimal monthlyIncome, BigDecimal monthlyDebtPayments, BigDecimal outstandingDebt,
      boolean creditIncidentRegistered) {
    this.id = id;
    this.lastName = lastName;
    this.firstName = firstName;
    this.birthDate = birthDate;
    this.monthlyIncome = monthlyIncome;
    this.monthlyDebtPayments = monthlyDebtPayments;
    this.outstandingDebt = outstandingDebt;
    this.creditIncidentRegistered = creditIncidentRegistered;
  }

  public String getId() {
    return id;
  }

  public String getLastName() {
    return lastName;
  }

  public String getFirstName() {
    return firstName;
  }

  public LocalDate getBirthDate() {
    return birthDate;
  }

  public BigDecimal getMonthlyIncome() {
    return monthlyIncome;
  }

  public BigDecimal getMonthlyDebtPayments() {
    return monthlyDebtPayments;
  }

  public BigDecimal getOutstandingDebt() {
    return outstandingDebt;
  }

  public boolean isCreditIncidentRegistered() {
    return creditIncidentRegistered;
  }

  public BigDecimal getDebtRatio() {
    if (monthlyIncome == null || monthlyDebtPayments == null
        || monthlyIncome.signum() == 0) {
      return null;
    }
    return monthlyDebtPayments.divide(monthlyIncome, 4, RoundingMode.HALF_UP);
  }

}