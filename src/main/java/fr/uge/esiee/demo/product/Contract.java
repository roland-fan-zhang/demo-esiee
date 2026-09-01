package fr.uge.esiee.demo.product;

public final class Contract {

  private Contract() {

  }

  public static String getOwner(FinancialProduct financialProduct) {
    return switch (financialProduct) {
      case Credit credit -> credit.owner();
      case Insurance insurance -> insurance.owner();
      // default -> null;
    };
  }

  static void main() {
    var credit = new Credit("123", "Rayan Grib", 300);
    var insurance = new Insurance("000", "Rémi Forax");
    IO.println(getOwner(credit) + ", " + getOwner(insurance));
  }
}