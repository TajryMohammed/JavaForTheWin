package org.tajry.a14_design_patterns.creational.factory_method.with_pattern.ex2_example;

public class IBankProviderA implements IBank{
    @Override
    public void withdrew() {
        System.out.println("withdrew from bank-A");
    }
}
