package org.tajry.a07_iterator;




import java.util.ArrayList;
import java.util.ListIterator;

public class Explication05ListIterator {

    public static void main(String[] args) {

        ArrayList<Integer> arrlist = new ArrayList<Integer>();

        arrlist.add(10);
        arrlist.add(20);
        arrlist.add(30);
        arrlist.add(40);
        arrlist.add(50);


       

        ListIterator<Integer> listIter = arrlist.listIterator();

        while (listIter.hasNext()){
            System.out.println(listIter.next());
        }

       

        System.out.println("********* backward *********");

        while (listIter.hasPrevious()){
            System.out.println(listIter.previous());
        }

    }
}
