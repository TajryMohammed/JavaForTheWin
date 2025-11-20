package org.tajry.a05_generics.exercices.ex2;

import java.util.ArrayList;
import java.util.List;

public class ListeTriable<T extends Comparable<T>>{

    private List<T> items = new ArrayList<>();

    public void ajouter(T item){
        items.add(item);
    }

    

}
