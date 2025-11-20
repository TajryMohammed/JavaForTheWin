package org.tajry.a11_method_reference.a_instance_member_method.ex1;

import java.util.function.Function;

/* Instance::member Method   with   Function */

public class Main {

    public static void main(String[] args) {


        Person person = new Person("Mahmoud");


        // lambda expression :

        Function<Person, String> getPersonName = person1 -> person.getName();

        Function<Person, String> getPersonName2 = person1 -> person.printMyName(person);

        // Methode reference :

        Function<Person, String> getPersonNameByReference = Person::getName;

        Function<Person, String> getPersonNameByReference2 = person::printMyName;





    }
}
