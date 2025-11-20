package org.tajry.a14_design_patterns.creational.factory_method.with_pattern.ex2_example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter you card : ");

        IBankFactory iBankFactory = new IBankFactoryImpl();

        IBank iBank = iBankFactory.getBank(input.next());

        iBank.withdrew();


    }

}
