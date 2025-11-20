package org.tajry.a05_generics.cs1;

/*
    1- here we're going to Explain how to
    force the 'Container2' to have only
    a specific 'Data Type'
*/

class Container2<T extends Number>{  // 2- here this container will be able to have only numbers, like (Integer,Double...) cause those classes extends the 'Number' class

    T value;

}


public class Explication02 {

    public static void main(String[] args) {

        /* now, if we give this container a different type neither 'Numbers' will not accept them */

        // Container2<String> cont = new Container2<String>(); // not Correct
        Container2<Double> cont = new Container2<Double>(); // Correct
        Container2<Integer> cont2 = new Container2<Integer>(); // Correct
        Container2<Number> cont3 = new Container2<Number>(); // Correct, this is the base class of all Numbers
        //Container2<Object> cont4 = new Container2<Object>(); // not correct, cause object can be any other DataType
        Container2<Float> cont5 = new Container2<Float>(); // Correct


    }

}
