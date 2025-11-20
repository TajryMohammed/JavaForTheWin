package org.tajry.a14_design_patterns.creational.builder;

public class Main {

    public static void main(String[] args) {

        Person person = new Person.Builder()
                .setName("Mahmoud")
                .build();

        System.out.println(person);


    }

}
