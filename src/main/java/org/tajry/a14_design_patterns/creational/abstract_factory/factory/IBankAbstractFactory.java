package org.tajry.a14_design_patterns.creational.abstract_factory.factory;

import org.tajry.a14_design_patterns.creational.abstract_factory.bank.IBank;
import org.tajry.a14_design_patterns.creational.abstract_factory.card.ICard;

public interface IBankAbstractFactory {

    IBank getBank(String number);
    ICard getType(String number);

}
