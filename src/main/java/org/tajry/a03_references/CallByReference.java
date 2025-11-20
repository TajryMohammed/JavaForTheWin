package org.tajry.a03_references;



public class CallByReference {


    // Attributes of the Class :

        private int number;


    // Constructor :

        public CallByReference(int number){
            this.number = number;
        }

    // Methode :

        public static void IncreaseNumber(CallByReference num /* 123456 */){
            num.number++;
            System.out.println(num.number);
        }

    // main method :

        public static void main(String[] args){


            //CallByReference obj /* 123456 */ = new CallByReference();
            //obj.number = 5;

            IncreaseNumber(new CallByReference(5));

        }








}
