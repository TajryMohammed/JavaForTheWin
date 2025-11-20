package org.tajry.a11_method_reference.a_instance_member_method.ex3;

/* Instance::member Method   with   Supplier */


import java.util.function.Supplier;

public class Main {


    public static void main(String[] args) {

        Person person = new Person("Mahmoud");

        // lambda expression :

        Supplier<String> personSupplier = () -> person.getName();

        // Method reference :

        Supplier<String> personSupplierReference = person::getName;



    }

}
