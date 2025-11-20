package org.tajry.a14_design_patterns.creational.singleton;

public class Main {
    public static void main(String[] args) {

        User us1 = User.getInstance();

        System.out.println(us1.getNumber()); // 1

        /* ------------------------------------------ */

        User us2 = User.getInstance();

        System.out.println(us2.getNumber()); // 2

        /* ------------------------------------------ */

        User us3 = User.getInstance();

        System.out.println(us3.getNumber()); // 3




    }
}
