package org.tajry.a14_design_patterns.creational.builder;

public class Person {

    private String name;
    private String address;
    private int age;


    public Person(Builder builder){
        this.name = builder.name;
        this.address = builder.address;
        this.age = builder.age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", age=" + age +
                '}';
    }

    public static class Builder {

        private String name;
        private String address;
        private int age;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setAddress(String address) {
            this.address = address;
            return this;
        }

        public Builder setAge(int age) {
            this.age = age;
            return this;
        }

        public Person build(){
            return new Person(this);
        }

    }

}
