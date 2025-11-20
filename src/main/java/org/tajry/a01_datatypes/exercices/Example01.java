package org.tajry.a01_datatypes.exercices;

public class Example01 {

    public static void main(String[] args) {
        ex();
    }


    static void ex(){

        // autoboxing :

        int i = 100;
        Integer integer = Integer.valueOf(i);
        System.out.println(integer);

        // unboxing :

        Integer integer1 = 200;
        int i1 = integer1.intValue();




    }
}
