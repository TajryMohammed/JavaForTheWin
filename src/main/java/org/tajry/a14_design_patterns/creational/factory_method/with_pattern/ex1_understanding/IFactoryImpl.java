package org.tajry.a14_design_patterns.creational.factory_method.with_pattern.ex1_understanding;

public class IFactoryImpl implements IFactory{


    @Override
    public IProduct getProduct() {
        return new IProductImplB();
    }


}
