package fr.uge.esiee.demo.product;

public record Credit(String creditId, String owner, int amount) implements FinancialProduct {

}
