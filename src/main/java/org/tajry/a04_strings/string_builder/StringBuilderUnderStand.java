package org.tajry.a04_strings.string_builder;

public class StringBuilderUnderStand {


    public StringBuilderUnderStand(){


    }


    public static void S_append(){


        StringBuilder name = new StringBuilder();

        /* append() method */

            name.append("Mahmoud");
            System.out.println(name);
            name.append(" Tajry");
            System.out.println(name);


            String name2 = " Thank you God for every things";

            name.append(name2);

            System.out.println(name);


        /* Insert() method */

            name.insert(14,"say ");

            System.out.println(name);


        /* replace() methode */

            name.replace(0,6,"Mohammed");

            System.out.println(name);


        /* delete() methode */

            name.delete(8,9);

            System.out.println(name);


    }







    public static void main(String[] args) {

        S_append();

        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append("Mahmoud");

        System.out.println(stringBuilder.reverse());


    }

}
