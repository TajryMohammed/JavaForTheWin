package org.tajry.a12_streams_operations.ex1;

import java.util.Arrays;
import java.util.List;

/*
        Utilise un Stream pour filtrer les noms qui commencent par la lettre 'A' ou 'B'.

        Collecte ces noms dans une nouvelle liste.

        Affiche cette nouvelle liste.
*/

public class Main {

    public static void main(String[] args) {


        List<String> noms = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve", "Frank");

        List<String> filteredNames = noms.stream()
                .filter(nams -> nams.startsWith("A") || nams.startsWith("B"))
                .toList();

        System.out.println(filteredNames);


    }
}
