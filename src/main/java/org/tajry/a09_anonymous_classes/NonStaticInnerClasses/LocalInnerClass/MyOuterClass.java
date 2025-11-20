package org.tajry.a09_anonymous_classes.NonStaticInnerClasses.LocalInnerClass;



public class MyOuterClass {



        private String name = "Mahmoud";


 

        public void myMethod(){

            class localInnerClass{  


                int ID = 779054;

                public void Show(){
                    System.out.println("this is method Show() of the 'Local Inner Class' inside myMethod() of 'OuterClass', and Your name is : " + name + " ID : " + ID);
                }
            }


            localInnerClass lic = new localInnerClass();

            lic.Show();


        }




    public static void main(String[] args) {


        

        MyOuterClass obj = new MyOuterClass();
        obj.myMethod();

    }
}
