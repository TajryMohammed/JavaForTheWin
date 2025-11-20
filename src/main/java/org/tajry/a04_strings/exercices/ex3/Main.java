package org.tajry.a04_strings.exercices.ex3;

/**
 * Exercice 3 — Manipulation de StringBuffer <br><br>
 *
 * Écris une méthode qui :
 * <ol>
 *   <li>Reçoit en paramètre une chaîne de caractères.</li>
 *   <li>Utilise StringBuffer pour :
 *     <ul>
 *       <li>Supprimer les 3 premiers caractères,</li>
 *       <li>Remplacer tous les 'a' par '@',</li>
 *       <li>Ajouter " FIN" à la fin,</li>
 *       <li>Retourner le résultat final.</li>
 *     </ul>
 *   </li>
 * </ol>
 *
 * <b>Exemple</b><br>
 * Entrée : <code>"abracadabra"</code><br>
 * Sortie : <code>"r@c@d@br@ FIN"</code>
 *
 */


public class Main {

    public static String textTransformer(String text){
        return new StringBuffer(text.replace('a','@'))
                .delete(0,3)
                .append(" FIN").toString();
    }


    public static void main(String[] args) {

        String text = "abracadabra";
        System.out.println(textTransformer(text));

    }

}
