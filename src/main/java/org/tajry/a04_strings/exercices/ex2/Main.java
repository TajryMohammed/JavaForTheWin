package org.tajry.a04_strings.exercices.ex2;

/**
 * Exercice 2 — Manipulation de StringBuilder <br><br>
 *
 * Écris une méthode qui :
 * <ol>
 *   <li>Reçoit en paramètre une phrase (String).</li>
 *   <li>Transforme cette phrase avec StringBuilder pour :
 *     <ul>
 *       <li>Ajouter "!!!" à la fin</li>
 *       <li>Remplacer toutes les occurrences du mot "Java" par "Python",</li>
 *       <li>Insérer "Début: " au tout début de la phrase</li>
 *     </ul>
 *   </li>
 * </ol>
 *
 * <b>Exemple</b><br>
 * Entrée : <code>"J'aime Java et Java est cool"</code><br>
 * Sortie : <code>"Début: J'aime Python et Python est cool!!!"</code>
 *
 * @param input chaîne à transformer
 * @return chaîne transformée sans espaces, en majuscules et inversée
 */


public class Main {

    public static String textManipulator(String text){
        return new StringBuilder()
                .insert(0,"Début: ")
                .append(text.replace("Java","Python"))
                .append("!!!").toString();
    }


    public static void main(String[] args) {

        String text = "J'aime Java et Java est cool";

        System.out.println(textManipulator(text));

    }
}
