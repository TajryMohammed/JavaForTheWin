package org.tajry.a14_design_patterns.creational.abstract_factory.card;

public class ICardVisa implements ICard{
    @Override
    public void getCardType() {
        System.out.println("this is VisaCard");
    }
}
