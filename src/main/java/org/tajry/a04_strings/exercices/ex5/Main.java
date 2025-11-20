package org.tajry.a04_strings.exercices.ex5;


/**
 * Défi ultime — Manipulations avancées de chaînes <br><br>
 *
 * Écris une méthode qui :
 * <ol>
 *   <li>Reçoit une phrase en entrée.</li>
 *   <li>Effectue les transformations suivantes :
 *     <ul>
 *       <li>Supprime les espaces en début et fin (String).</li>
 *       <li>Remplace tous les mots "Java" par "Python" (String).</li>
 *       <li>Convertit la phrase en majuscules (StringBuilder).</li>
 *       <li>Inverse la phrase (StringBuilder).</li>
 *       <li>Remplace toutes les voyelles (A, E, I, O, U) par '*' (StringBuffer).</li>
 *       <li>Supprime les 2 premiers caractères de la chaîne finale (StringBuffer).</li>
 *       <li>Ajoute "!!!" à la fin (StringBuffer).</li>
 *     </ul>
 *   </li>
 *   <li>Retourne le résultat final.</li>
 * </ol>
 *
 * <b>Exemple</b><br>
 * Entrée : <code>" J'aime Java et Java est cool "</code><br>
 * Sortie : <code>"L**C T*S *HTYP N*HTYP 'M*J!!!"</code>
 *
 */


public class Main {

    public static String textTransformer(String text){

        // Supprime les espaces en début et fin (String).

        String trimmed = text.trim();

        // Remplace tous les mots "Java" par "Python" (String).

        String replaced = trimmed.replace("Java","Python");

        // Convertit la phrase en majuscules (StringBuilder).

        StringBuilder upperCased = new StringBuilder(replaced.toUpperCase());

        // Inverse la phrase (StringBuilder).

        String reversedString = upperCased.reverse().toString();


        // Remplace toutes les voyelles (A, E, I, O, U) par '*' (StringBuffer)


        StringBuffer asterisc = new StringBuffer(reversedString.replaceAll("[AEIOU]","*"));


        // Supprime les 2 premiers caractères de la chaîne finale (StringBuffer)

        asterisc.delete(0,2);

        // Ajoute "!!!" à la fin (StringBuffer)

        asterisc.append("!!!");

        // etourne le résultat final

        return asterisc.toString();
    }


    public static void main(String[] args) {

        String text = " J'aime Java et Java est cool ";

        System.out.println(textTransformer(text));



    }

}
