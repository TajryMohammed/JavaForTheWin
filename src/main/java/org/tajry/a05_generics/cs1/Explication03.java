package org.tajry.a05_generics.cs1;

import java.util.ArrayList;

class Container3<T extends Number>{

    T value;


    /* 1 - let's create a method called Demo that's accepts 'ArrayList' of just 'Integer'*/

    public void Demo(ArrayList<Integer> arr){

    }

    /* 3 - Let's now create a method called Demo2 that's Accepts All type of Numbers */

    public void Demo2(ArrayList<? extends T> arr){

    }


}


public class Explication03 {

    public static void main(String[] args) {


        /* 2- Test Demo method : */

        Container3<Integer> cnt = new Container3<Integer>();
        cnt.Demo(new ArrayList<Integer>()); // work
        //cnt.Demo(new ArrayList<Double>()); // not work, cause we already define that Demo method accepts Arraylist of Integer
        //cnt.Demo(new ArrayList<Number>()); // not work also with the same reason



        /* 4- Test Demo2  */

        Container3<Number> cnt2 = new Container3<Number>();
        cnt2.Demo2(new ArrayList<Integer>());  // Correct, ? : Integer extends T : Number
        cnt2.Demo2(new ArrayList<Float>());   // Correct
        cnt2.Demo2(new ArrayList<Double>());  // Correct


    }


}

