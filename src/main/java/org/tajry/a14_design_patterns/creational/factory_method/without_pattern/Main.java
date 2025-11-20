package org.tajry.a14_design_patterns.creational.factory_method.without_pattern;

import java.util.Scanner;


public class Main {


    public static void example(){

        BankA bankA = new BankA();
        BankB bankB = new BankB();

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your card number : ");



        switch (Integer.parseInt(input.next().substring(0,5))){
            case 11111:
                bankA.withdrew();
                break;
            case 22222:
                bankB.withdrew();
                break;
            default:
                System.out.println("Bank unknown");
        }


    }



    public static void main(String[] args) {

        example();

    }


}
