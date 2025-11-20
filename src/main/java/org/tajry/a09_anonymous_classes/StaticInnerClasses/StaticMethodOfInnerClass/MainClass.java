package org.tajry.a09_anonymous_classes.StaticInnerClasses.StaticMethodOfInnerClass;


public class MainClass {

    // Attributs :

    private static String name = "Mahmoud";
    private static int ID = 779054;


    // Static Inner Class 'with Static' methode :

    static class InnerClass {

        public static void ShowFromStaticInnerClass(){
            System.out.println("My name is " + name + " and my ID is " + ID);
        }


    }


    public static void main(String[] args) {

        // Testing :

            MainClass.InnerClass.ShowFromStaticInnerClass();    

    }
}
