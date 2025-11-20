package org.tajry.a04_strings.string_buffer;

public class Main {

    /*
        sb.append("text");     // ajoute à la fin
        sb.insert(5, "Java");  // insère à une position donnée
        sb.replace(0, 5, "Hi"); // remplace une portion
        sb.delete(3, 7);       // supprime une portion
        sb.reverse();          // inverse la chaîne
    */


    public static void main(String[] args) {

        example01();

    }


    static void example01(){

        StringBuffer stringBuffer = new StringBuffer();

        stringBuffer.append("Mahmoud").append("Tajry");

        System.out.println(stringBuffer.reverse());


    }

}
