package org.tajry.a05_generics.cs1;


import java.util.ArrayList;

public class Explication00 {

    public static void main(String[] args) {

        /* 1- Creation of an Arraylist */

        ArrayList list = new ArrayList();


        /* 2- here we have no type safety */

        list.add(15);
        list.add("Test");
        list.add(true);
        list.add(15.86);
        list.add("15");


        /* 3- for example we want to put value of index 1 into a variable */

        int i = (Integer) list.get(1);  // here we have no compile error, but when we run the programme it generates a RunTime Error cause the value of
        // index 1 not (Integer), so it's will be better if we got compile Error than RunTime Error cause that's will give
        // us to solve the problem earlier

        // -----------------------------------------------------------------------------------

        /* JUST AN INFORMATION ABOUT parsInt() METHOD

               int val = Integer.parseInt((String) list.get(4));
               System.out.println(val);

               // or

               int val2 = Integer.parseInt(list.get(4).toString());
               System.out.println(val2);

               -> 'parseInt()' is a method provided by the 'Integer'
               -> Using parseInt to convert a string to an int
         */


        // -----------------------------------------------------------------------------------



        /* 4- so to solve this problem and check the error earlier, we need to specify the Type of the List */


        ArrayList<Integer> list2 = new ArrayList<Integer>();

        //list2.add("test"); // not correct
        list2.add(15);  // correct
        list2.add(16);  // correct
        list2.add(17);  // correct
        list2.add(18);  // correct
        list2.add(19);  // correct
        list2.add(Integer.parseInt("20"));  // correct


    }
}
