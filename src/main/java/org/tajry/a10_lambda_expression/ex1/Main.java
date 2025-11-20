package org.tajry.a10_lambda_expression.ex1;

public class Main {

    public static void main(String[] args) {


        SquareCalculator squareCalculator = number -> number * number;


        System.out.println(squareCalculator.squareOf(5));


    }
}
