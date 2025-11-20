package org.tajry.a14_design_patterns.creational.abstract_factory.factory;

import org.tajry.a14_design_patterns.creational.abstract_factory.bank.IBank;
import org.tajry.a14_design_patterns.creational.abstract_factory.bank.IBankProviderA;
import org.tajry.a14_design_patterns.creational.abstract_factory.bank.IBankProviderB;
import org.tajry.a14_design_patterns.creational.abstract_factory.card.ICard;
import org.tajry.a14_design_patterns.creational.abstract_factory.card.ICardMaster;
import org.tajry.a14_design_patterns.creational.abstract_factory.card.ICardVisa;

public class IBankAbstractFactoryImpl implements IBankAbstractFactory {


    @Override
    public IBank getBank(String number) {
        switch (Integer.parseInt(number.substring(0,5))){
            case 11111:
                return new IBankProviderA();
            case 22222:
                return new IBankProviderB();
            default:
                return null;
        }
    }

    @Override
    public ICard getType(String number) {
        switch (Integer.parseInt(number.substring(number.length()-2))){
            case 35:
                return new ICardMaster();
            case 36:
                return new ICardVisa();
            default:
                return null;
        }
    }
}
