package org.tajry.a12_streams_operations.ex2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/*
    Utilise un Stream pour transformer tous les noms de fruits en majuscules.

    Trie les noms de fruits par ordre alphabétique.

    Collecte le résultat dans une nouvelle liste et affiche-la.
*/

public class Main {

    public static void main(String[] args) {

        List<String> fruits = Arrays.asList("pomme", "banane", "cerise", "abricot", "mangue");



        List<String> fruitsFiltered = fruits.stream()
                .map(String::toUpperCase)
                .sorted()
                .toList();

        System.out.println(fruitsFiltered);

    }

}
