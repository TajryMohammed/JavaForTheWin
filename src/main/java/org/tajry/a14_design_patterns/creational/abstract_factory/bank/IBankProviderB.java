package org.tajry.a14_design_patterns.creational.abstract_factory.bank;

public class IBankProviderB implements IBank {
    @Override
    public void withdrew() {
        System.out.println("withdrew from bank-B");
    }
}
