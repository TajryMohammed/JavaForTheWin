package org.tajry.a04_strings;


/*
            f Java kaynin 2 dial toro9, ya2imma, bl (methodes) wla (operateur de comparaison) :

                - Methods :
                -----------
                    - equals() : case sensitive, permet de comparer le contenue des chaine de characters
                    - equalsIgnoreCase() : case no sensitive, aussi permet de comparer le contenue des chaine de characters
                    - compareTo() :


 */



public class StringEqual {
    public static void main(String[] args){

        String s1 = "Mohammed"; // content of s1 is 'Mohammed'
        String s2 = "Tajry"; // content of s2 is 'Tajry'
        String s3 = new String("Mohammed"); // content of s3 is 'Mohammed'
        String s4 = new String("mohammed"); // content of s3 is 'Mohammed'


        // Method 'equals()' compare the 'content' of a (String), also the method 'equals' is case sensitive:

        System.out.println(s1.equals(s2)); // false
        System.out.println(s1.equals(s3)); // true
        System.out.println(s2.equals(s3)); // false
        System.out.println(s3.equals(s4)); // false


        // (its the same as 'equals') but, Method 'equalsIgnoreCase()' case no sensitive

        System.out.println(s3.equalsIgnoreCase(s4));







    }



}
