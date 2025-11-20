package org.tajry.a11_method_reference.a_instance_member_method.ex2;

class Person {

    private String name;


    public Person(String name) {
        this.name = name;
    }


    public void sayHello() {
        System.out.println("Hello, my name is " + name);
    }
}
