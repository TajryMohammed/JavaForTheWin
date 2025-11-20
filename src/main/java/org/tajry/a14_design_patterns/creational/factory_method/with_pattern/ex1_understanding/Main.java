package org.tajry.a14_design_patterns.creational.factory_method.with_pattern.ex1_understanding;

public class Main {

    public static void main(String[] args) {

        IFactory iFactory = new IFactoryImpl();

        IProduct iProduct = iFactory.getProduct();

        iProduct.displayProduct();


    }
}
