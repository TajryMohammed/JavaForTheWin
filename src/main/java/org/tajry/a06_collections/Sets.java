package org.tajry.a06_collections;

/* les éléments (ne sont pas ordonnées) et (n'accepte pas les doublants) */

import java.util.*;

public class Sets {

    public static void main(String[] args) {

        Set<Object> objectSet = new HashSet<>();

        // addition :

        objectSet.add(15);
        objectSet.add(15);
        objectSet.add(15);
        objectSet.add("name");
        objectSet.add(true);

        // boucle sur une Set

            // methode 1 (Iterator) :

            Iterator<Object> it = objectSet.iterator();
            while (it.hasNext()) {
                System.out.println(it.next());
            }

            // methode 2 enhanced for-loop (recommended for sets)

            for (Object o : objectSet){
                System.out.println(o);
            }

            // methode 3 access by arrayList

            List<Object> list = new ArrayList<>(objectSet);
            for (int i = 0; i < list.size(); i++) {
                System.out.println(list.get(i));
            }

        // search :

            List<Object> trouve = new ArrayList<>(objectSet);
            System.out.println("Search : " + trouve.get(0));


        // delete :

            objectSet.remove(15);

        // vider la liste :

            objectSet.clear();


        // verifier un element s'il existe

            objectSet.contains("name");


        // prendre le premier element

            List<Object> firstElement = new ArrayList<>(objectSet);
            System.out.println("get first : " + trouve.getFirst());


        // prendre le dernier element

            List<Object> lastElement = new ArrayList<>(objectSet);
            System.out.println("get last : " + trouve.getLast());



    }

}
