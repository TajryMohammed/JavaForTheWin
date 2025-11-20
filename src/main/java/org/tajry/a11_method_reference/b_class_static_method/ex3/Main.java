package org.tajry.a11_method_reference.b_class_static_method.ex3;


/*  Class::static Method   with   Supplier */

import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {


        // lambda expression

        Supplier<Double> supplier = () -> RandomUtils.getRandom();


        // method reference

        Supplier<Double> supplierReference = RandomUtils::getRandom;

    }


}
