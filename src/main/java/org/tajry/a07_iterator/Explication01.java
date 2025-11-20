package org.tajry.a07_iterator;

import java.util.ArrayList;
import java.util.Iterator;

public class Explication01 {

    public static void main(String[] args) {

        ArrayList<String> Cars = new ArrayList<String>();
        Cars.add("Golf");
        Cars.add("Mercedes");
        Cars.add("BMW");

        /* Make Iterator : */

        System.out.println("Example 1 : ");
        Iterator<String> it = Cars.iterator();
        System.out.println(it.next());



        /* loop while has Next item : */
        System.out.println("Example 2 : ");

        while (it.hasNext()){
            System.out.println(it.next());
        }

    }
}
