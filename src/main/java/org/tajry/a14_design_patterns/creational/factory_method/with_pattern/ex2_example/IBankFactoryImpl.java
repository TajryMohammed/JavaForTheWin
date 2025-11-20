package org.tajry.a14_design_patterns.creational.factory_method.with_pattern.ex2_example;

public class IBankFactoryImpl implements IBankFactory{
    @Override
    public IBank getBank(String number) {
        switch (Integer.parseInt(number.substring(0,5))){
            case 11111:
                return new IBankProviderA();
            case 22222:
                return new IBankProviderB();
            default:
                return null;
        }
    }
}
