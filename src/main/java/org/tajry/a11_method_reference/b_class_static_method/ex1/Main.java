package org.tajry.a11_method_reference.b_class_static_method.ex1;

/*  Class::static Method   with   Function */

import java.util.function.Function;

public class Main {

    public static void main(String[] args) {


        // Lambda expression :

        Function<Integer, Integer> function = number -> MathUtils.square(number);


        // Method Reference :

        Function<Integer, Integer> functionReference = MathUtils::square;



    }


}
