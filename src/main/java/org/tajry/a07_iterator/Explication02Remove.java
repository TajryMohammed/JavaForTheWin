package org.tajry.a07_iterator;

import java.util.ArrayList;
import java.util.Iterator;

public class Explication02Remove {

    public static void main(String[] args) {

        ArrayList<Integer> arrlist = new ArrayList<Integer>();

        arrlist.add(10);
        arrlist.add(20);
        arrlist.add(30);
        arrlist.add(40);
        arrlist.add(50);

        Iterator<Integer> it = arrlist.iterator();

        while(it.hasNext()){
            System.out.println(it.next());
        }


        /* Now we're going to learn how to remove something */

        Iterator<Integer> it2 = arrlist.iterator();

        while(it2.hasNext()){
            it2.next();
            it2.remove();
        }

        // check now the content after remove :

        System.out.println(arrlist.size());


    }

}
