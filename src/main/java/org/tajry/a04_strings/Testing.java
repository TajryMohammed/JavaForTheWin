package org.tajry.a04_strings;


public class Testing {

    public static void main(String[] args) {


        /*
            First Thing first khassna n3arfo anna ila matalan drna :
                String Name = "Test";
            et 7na deja kan 3arfo anna l (memory) hia zouj dial l7ajat (Stack & heap)
            alors :
                f (Stack) kayna (Address) dial l value li hia ("Test");
                f (heap) kayna fostha (String pool) o fost had (String Pool) kayna l valeur ("Test")
        */

        /* Test 1 */


            String name = "Mohammed";
            String secondname = "Mohammed";

            /*
                hna les variables (name) et (secondname) 3ndhom nafs 'Address' li kat indiqué 3la la valeur (object)
                li smito "Mohammed" li kayn fl (heap memory) specifiquement f (String Pool)
            */


            if (name == secondname){
                System.out.println("True");
            }else{
                System.out.println("False");
            }


        /* Test 2 */

            String test1 = "this is the first text";
            String test2 = "this is the first text";

            test2 = "this is modified text";

            /*
                hna f had l 7alla rah :
                    test1 : mazala fiha l'address dial object li howa 'this is the first text'
                    test2 : mab9atch 3ndha l'address dial object li howa 'this is the first text'
                            mai wllat 3ndha address jdida dial object li howa : "this is modified text"
            */

            if (test1 == test2){
                System.out.println("True");
            }else{
                System.out.println("False");
            }



        /* Test 3 */

            String text = "Mohammed";

            text = "Mahmoud";

            /*
                hna l (object) "Mohammed" wllat (garbage value) wli jma3ha wa7ed l blan f java kaytsamma (Garbage collector)
            */

            System.out.println(text);

    }
}
