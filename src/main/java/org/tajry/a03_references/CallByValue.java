package org.tajry.a03_references;

public class CallByValue {


    public static void IncreaseNumber(int num){
        num++;
    }



    public static void main(String[] args){

        int number = 5;

        IncreaseNumber(number);

        System.out.println("Number : " + number);


    }


}
