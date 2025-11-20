package org.tajry.a04_strings.exercices.ex4;


/**
 * Exercice bonus — Combinaison String, StringBuilder, StringBuffer <br><br>
 *
 * Écris une méthode qui :
 * <ol>
 *   <li>Reçoit en paramètre une phrase (String).</li>
 *   <li>Effectue les transformations suivantes :
 *     <ul>
 *       <li>Supprime tous les espaces au début et à la fin (String).</li>
 *       <li>Transforme la phrase en majuscules (StringBuilder).</li>
 *       <li>Inverse la phrase (StringBuilder).</li>
 *       <li>Remplace toutes les occurrences de 'E' par '*' (StringBuffer).</li>
 *       <li>Ajoute "!" à la fin (StringBuffer).</li>
 *     </ul>
 *   </li>
 *   <li>Retourne le résultat final.</li>
 * </ol>
 *
 * <b>Exemple</b><br>
 * Entrée : <code>" Je teste Java "</code><br>
 * Sortie : <code>"AVAJ ATS*T *J!"</code>
 *
 */


public class Main {

    public static String textTransformer(String text){
        // Supprimer les espaces en début et fin
        String trimmed = text.trim();

        // Mettre en majuscules
        String upper = trimmed.toUpperCase();

        // Inverser la chaîne
        String reversed = new StringBuilder(upper).reverse().toString();

        // Remplacer les 'E' par '*'
        StringBuffer buffer = new StringBuffer(reversed.replace("E", "*"));

        // Ajouter '!' à la fin
        buffer.append("!");

        // Retourner le résultat final
        return buffer.toString();
    }

    public static void main(String[] args) {

        String text =  "Je teste Java ";

        System.out.println(textTransformer(text));

    }
}
