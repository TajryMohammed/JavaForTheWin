package org.tajry.a05_generics.exercices.ex1;

public class Main {


    public static void main(String[] args) {

        Boite<String> boxString = new Boite<>();
        Boite<Integer> boxInteger = new Boite<>();

        boxString.mettre("Apple");
        System.out.println("fetched : " + boxString.prendre());

        boxInteger.mettre(15);
        System.out.println("fetched : " + boxInteger.prendre());



    }

}
