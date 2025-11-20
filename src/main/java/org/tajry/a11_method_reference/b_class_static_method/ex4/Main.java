package org.tajry.a11_method_reference.b_class_static_method.ex4;

/*  Class::static Method   with   Predicate */

import java.util.function.Predicate;

public class Main {

    // lambda expression

    Predicate<String> predicate = name -> StringUtils.isEmpty(name);

    // method reference

    Predicate<String> predicateReference = StringUtils::isEmpty;

}
