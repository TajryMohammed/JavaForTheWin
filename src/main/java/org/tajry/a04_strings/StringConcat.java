package org.tajry.a04_strings;


public class StringConcat {

    public static void main(String[] args){


        /*
            La fonction 'concat()' permet de concatainer deux strings
        */


        /* Why Sting is Immutable */


            String name = "Mohammed";    // name (address) kayna f (stack), "Mohammed" kayna f (String pool fost l heap)

            name.concat("Tajry");  // hna maymkanch lina nghayro f la valeur dial string

            System.out.println(name);


                // donc le résulat est : 'Mohammed' parceque (String est immutable)


        /* How can we force String to be concatenated (assignment)*/

            name = name.concat(" Tajry");  // hna rah t créa (reference akhar) ya3ni (address) fl (Stack), of (heap) wlat 3ndna la
                                           // valeur (concatinated) ya3ni 'Mohammed Tajry' o (mohammed) wllat garbage value,
                                           // ya3ni (name) wlla (object aaaakhar)

            System.out.println(name);












    }



}
