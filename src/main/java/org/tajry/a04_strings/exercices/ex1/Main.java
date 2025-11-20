package org.tajry.a04_strings.exercices.ex1;

/**
 * Exercice 1 — Manipulation de String <br><br>
 *
 * Écris une méthode qui :
 * <ol>
 *   <li>Reçoit en paramètre une chaîne de caractères.</li>
 *   <li>Retourne une nouvelle chaîne où :
 *     <ul>
 *       <li>tous les espaces sont supprimés,</li>
 *       <li>tous les caractères sont en majuscule,</li>
 *       <li>et le résultat est inversé.</li>
 *     </ul>
 *   </li>
 * </ol>
 *
 * <b>Exemple</b><br>
 * Entrée : <code>"Java est cool"</code><br>
 * Sortie : <code>"LOOC TSE AVAJ"</code>
 *
 * @param input chaîne à transformer
 * @return chaîne transformée sans espaces, en majuscules et inversée
 */


public class Main {

    public static String stringTransformer(String text){
        return new StringBuilder(text.replace(" ", "")) // supprimer les espaces
                .reverse() // inverser le text
                .toString() // caster vers String
                .toUpperCase(); // rendre le text en majuscule
    }


    public static void main(String[] args) {

        String name = "   Mahmoud        tajry ";
        System.out.println(stringTransformer(name));

    }

}
