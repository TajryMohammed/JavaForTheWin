package org.tajry.a11_method_reference.b_class_static_method.ex2;


/*  Class::static Method   with   Consumer */

import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {


        // lambda expression

        Consumer<String> consumer = name -> Printer.print(name);


        // method reference

        Consumer<String> consumerReference = Printer::print;





    }
}
