package org.tajry.a14_design_patterns.creational.abstract_factory;

import org.tajry.a14_design_patterns.creational.abstract_factory.bank.IBank;
import org.tajry.a14_design_patterns.creational.abstract_factory.card.ICard;
import org.tajry.a14_design_patterns.creational.abstract_factory.factory.IBankAbstractFactory;
import org.tajry.a14_design_patterns.creational.abstract_factory.factory.IBankAbstractFactoryImpl;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter you card : ");
        String cardNumber = input.next();


        IBankAbstractFactory iBankFactory = new IBankAbstractFactoryImpl();



        IBank iBank = iBankFactory.getBank(cardNumber);
        iBank.withdrew();

        ICard iCard = iBankFactory.getType(cardNumber);
        iCard.getCardType();




    }

}
