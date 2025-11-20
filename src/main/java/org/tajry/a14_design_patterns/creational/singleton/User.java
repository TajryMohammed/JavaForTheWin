package org.tajry.a14_design_patterns.creational.singleton;

public class User {


    private static final User user = new User();

    private int number = 1;

    public int getNumber(){
        return number++;
    }

    private User(){

    }


    public static User getInstance(){
        return user;
    }

}
