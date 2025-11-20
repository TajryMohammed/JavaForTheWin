package org.tajry.a07_iterator;

import java.util.ArrayList;
import java.util.Iterator;

public class Explication04RemoveIndex {


    public static void RemoveIndex(ArrayList<?> arr,Object n){

        Iterator<?> iter = arr.iterator();

        while(iter.hasNext()){
            if(iter.next().equals(n)){
                iter.remove();
            }
        }
    }


    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();

        list.add("Morocco");
        list.add("hi");
        list.add("hello");
        list.add("USA");
        list.add("Canada");


        /* remove morocco */

        RemoveIndex(list, "Morocco");

        /* check result */

        System.out.println(list);

    }
}

