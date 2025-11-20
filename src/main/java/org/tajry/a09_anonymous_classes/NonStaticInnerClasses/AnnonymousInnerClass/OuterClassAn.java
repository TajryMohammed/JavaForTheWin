package org.tajry.a09_anonymous_classes.NonStaticInnerClasses.AnnonymousInnerClass;



public class OuterClassAn {

    public static void main(String[] args) {


        // Anonymous Class :

        AbstractClass OverrideAbstClassMethod = new AbstractClass() { /* Start of Anonymous Class */
            @Override
            public void name() {
                System.out.println("this is the Method inside the Anonymous Class");
            }
        }; /* End of Anonymous Class */

        /* ------------------------------------------------------------------------------------------- */



        // Test :

        OverrideAbstClassMethod.name();


    }
}
