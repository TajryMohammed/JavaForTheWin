package org.tajry.a05_generics.exercices.ex1;

public class Boite<T> {

    private T contenu;

    public void mettre(T item){
        this.contenu = item;
    }

    public T prendre(){
        return contenu;
    }

}
