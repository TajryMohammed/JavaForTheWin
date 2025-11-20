package org.tajry.a11_method_reference.a_instance_member_method.ex4;

/* Instance::member Method    avec     Predicate */

import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {


        Person person = new Person("Mahmoud");

        // lambda expression :

        Predicate<Person> personPredicate = person1 -> person1.isNameEmpty();

        // method reference :

        Predicate<Person> personPredicateReference = Person::isNameEmpty;




    }
}
