package org.tajry.a05_generics.cs1;


/* Creat a generic class */

class Container<T> {

    // ------------ Attributes ------------ :

    T value; // this is the correct one

    Integer value2;  // here we impose that's this value has to be Integer
    Object value3;   // here we ignore the Type-Safety

    T valueTypeTest;
    public void showType(){
        System.out.println("The type of Value is : " + valueTypeTest.getClass().getName());
    }

    // ------------ Getters & Setters ------------ :

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}



public class Explication01 {

    public static void main(String[] args) {

        Container<Integer> conteneur = new Container<Integer>();

        /*
            here when we specify the type of the Container by (Integer), in this class become like :
              class Container<Integer> {
                    Integer value;
                    public Integer getValue(){
                        return value;
                    }
                }
        */


        conteneur.value = 15;
        System.out.println(conteneur.getValue());



        // check the type of value :
        conteneur.valueTypeTest = 15;
        conteneur.showType();

    }

}
