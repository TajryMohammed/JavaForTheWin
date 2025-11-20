package org.tajry.a12_streams_operations.ex3;

/*
    Utilise un Stream pour filtrer les nombres supérieurs à 10.

    Multiplie chaque nombre filtré par 2.

    Calcule la somme de ces nombres transformés.

    Affiche le résultat final.

*/

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Integer> nombres = Arrays.asList(5, 12, 8, 20, 7, 15, 3);

        int result = nombres.stream()
                .filter(n -> n>10)
                .map(n -> n*2)
                .reduce(0,(c,n) -> c+n);

        System.out.println(result);

    }
}
