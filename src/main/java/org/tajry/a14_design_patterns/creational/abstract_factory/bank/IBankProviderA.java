package org.tajry.a14_design_patterns.creational.abstract_factory.bank;

public class IBankProviderA implements IBank {
    @Override
    public void withdrew() {
        System.out.println("withdrew from bank-A");
    }
}
