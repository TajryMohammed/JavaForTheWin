package org.tajry.a09_anonymous_classes.NonStaticInnerClasses.innerClasses;


    // OuterClass :

    public class OuterClass {


        // OuterClass Attributes :

        private String Name = "Mahmoud";


        // InnerClass :

        class InnerClass {
            public void Display(){
                System.out.println("My Name is : " + Name);
            }

    }


    public static void main(String[] args) {

            OuterClass Var = new OuterClass();     
            OuterClass.InnerClass Var2 = Var.new InnerClass();    


            Var2.Display(); 






    }

}
