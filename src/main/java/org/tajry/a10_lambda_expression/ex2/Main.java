package org.tajry.a10_lambda_expression.ex2;

public class Main {

    public static void main(String[] args) {


        NumberComparator numberComparator1 = (a,b) -> a>b ? a : b;
        NumberComparator numberComparator2 = (a,b) -> Math.max(a,b);

        System.out.println(numberComparator1.intComparator(7,12));
        System.out.println(numberComparator2.intComparator(7,12));


    }
}
