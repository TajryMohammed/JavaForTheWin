package org.tajry.a07_iterator;

import java.util.*;


class myOwnIterator<T> implements Iterator<T>{

    // Attributes :

    private List<T> mylist = null;
    private int index = 0;

    // Constructor :

    public myOwnIterator(List<T> list){
        this.mylist = list;
    }

    // Methods :

    @Override
    public boolean hasNext() {
        return this.index < this.mylist.size();
    }

    @Override
    public T next() {
        return this.mylist.get(index++);
    }

    @Override
    public void remove(){};

}




public class Explication06MakeOwnIterator {

    public static void main(String[] args) {

        ArrayList<Integer> arrlist = new ArrayList<Integer>();

        arrlist.add(10);
        arrlist.add(20);
        arrlist.add(30);
        arrlist.add(40);
        arrlist.add(50);


        /* Test my Iterator */

        myOwnIterator<Integer> it = new myOwnIterator<Integer>(arrlist); // here in the constructor we put the list

        while (it.hasNext()){
            System.out.println(it.next());
        }

    }
}
