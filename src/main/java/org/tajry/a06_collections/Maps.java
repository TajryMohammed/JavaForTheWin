package org.tajry.a06_collections;

import java.util.*;

/* les éléments sont ajoutés sous forme de paire **clé/valeur** et pas par **indice** */

public class Maps {

    public static void main(String[] args) {

        Map<Long, String> namesMap = new HashMap<>();


        // addition :

        namesMap.put(1L,"Mahmoud");
        namesMap.put(2L,"Tajry");
        namesMap.put(3L,"Mohamed");


        // boucle sur une Map

            for (Long key : namesMap.keySet()){
                System.out.println("Key : " + key);
            }

            for (String name : namesMap.values()) {
                System.out.println("Value: " + name);
            }

            for (Long key : namesMap.keySet()){
                System.out.println("Key : " + key + " Value : " + namesMap.get(key));
            }

            namesMap.forEach((key, value) -> {
                System.out.println(key + " → " + value);
            });

            Iterator<Map.Entry<Long, String>> it = namesMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Long, String> entry = it.next();
                System.out.println(entry.getKey() + " = " + entry.getValue());
            }



        // search :

            namesMap.get(2L);


        // delete :

            namesMap.remove(3L);


        // vider la liste :

            namesMap.clear();


        // verifier un element s'il existe

            namesMap.containsKey(1L);
            namesMap.containsValue("Mahmoud");





    }

}
