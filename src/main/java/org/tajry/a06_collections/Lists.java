package org.tajry.a06_collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

/* permet de stocker les éléments d'une facon ordonnée et utilise des indices numérique */

public class Lists {

    public static void main(String[] args) {

        /* ----------------------------------------- ArrayList ----------------------------------------- */

        /*
            utilise un tableau pour stocker les élements.
            Avantage : Performante dans l'accées aléatoire aux elements par indice, par example myList.get(1)
        */



        List<Object> objectArrayList = new ArrayList<>();

        // addition :

            objectArrayList.add("name");
            objectArrayList.add(15);
            objectArrayList.add(true);

        // search :

            objectArrayList.get(0);

        // delete :

            objectArrayList.remove(0);

        // vider la liste :

            objectArrayList.clear();

        // verifier un element s'il existe

            objectArrayList.contains(15);

        // prendre le premier element

            objectArrayList.getFirst();

        // prendre le dernier element

            objectArrayList.getLast();

        // boucle sur une liste

            for (Object o : objectArrayList){
                System.out.println(o);
            }

            for (int i = 0; i < objectArrayList.size(); i++) {
                System.out.println(objectArrayList.get(i));
            }


        /* ----------------------------------------- LinkedList ----------------------------------------- */

        /*
            utilise une liste doublement chainée
            Avantage : Performante dans les opérations d'insertion et supression.
        */

        List<Object> objectLinkedList = new LinkedList<>();




        /* ----------------------------------------- Vector ----------------------------------------- */

        /*
        thread safe (les opérations sont synchronisé).
        - Avantage :
            - Thread-safe : - toutes les opérations sont synchronisées, donc adaptées aux environnements multi-threads.
                            - Permet aussi l’accès rapide aux éléments par indice.

        - Inconvénient :
            - Moins performante qu’ArrayList en monothread, à cause du coût de la synchronisation inutile
        */



        List<Object> objectVector = new Vector<>();






    }

}
