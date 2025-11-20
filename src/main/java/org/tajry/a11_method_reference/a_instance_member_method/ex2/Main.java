package org.tajry.a11_method_reference.a_instance_member_method.ex2;

/* Instance::member Method   with   Consumer */

import java.util.function.Consumer;

public class Main {

    public static void main(String[] args) {

        Person person = new Person("Mahmoud");

        // lambda expression :

        Consumer<Person> personConsumer = p -> p.sayHello();


        // reference method :

        Consumer<Person> personConsumerReference  = Person::sayHello;





    }

}
