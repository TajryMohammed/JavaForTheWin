package org.tajry.a09_anonymous_classes.StaticInnerClasses.NonStaticMethodOfInnerClass;



public class MainClass {


    // Static Attributes :

    private static String name = "Mahmoud";
    private static int ID = 779054;
    private String nonstaticvar = "test";    



    // 'Static' InnerClass 'with Non-Static' Methode :

    public static class InnerClass {

        public void ShowFromStaticInnerClass(){
            System.out.println("My name is " + name + " and my ID is " + ID /* + nonstaticvar */);
        }

    }



    public static void main(String[] args) {

        // Testing :

        MainClass.InnerClass obj = new MainClass.InnerClass();  
        obj.ShowFromStaticInnerClass();

    }
}
