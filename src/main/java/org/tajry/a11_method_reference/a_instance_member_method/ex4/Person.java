package org.tajry.a11_method_reference.a_instance_member_method.ex4;

class Person {

    private String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean isNameEmpty(){
        return this.name.isEmpty();
    }

}