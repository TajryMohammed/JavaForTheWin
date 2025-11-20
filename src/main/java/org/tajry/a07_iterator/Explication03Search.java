package org.tajry.a07_iterator;

import java.util.ArrayList;
import java.util.Iterator;

public class Explication03Search {


    /* search for an item using iterator */

    public static String search(ArrayList<Integer> arr, int n){

        Iterator<Integer> it = arr.iterator();

        while(it.hasNext()){

            if(it.next().equals(n)){
                return "yes there is";
            }
        }
        return "Sorry";
    }



    public static void main(String[] args) {

        ArrayList<Integer> arrlist = new ArrayList<Integer>();

        arrlist.add(10);
        arrlist.add(20);
        arrlist.add(30);
        arrlist.add(40);
        arrlist.add(50);


        System.out.println(search(arrlist,50));

    }
}
