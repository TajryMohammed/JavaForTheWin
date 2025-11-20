package org.tajry.a11_method_reference.a_instance_member_method.ex1;

class Person {

    private String name;



    public Person(String name) {
        this.name = name;
    }


    public String getName() {
        return name;
    }

    public String printMyName(Person name){
        return this.name;
    }


}
