package org.tajry.a08_recusion;



public class Recursivity {


    public Recursivity(){

        // check performance of interative (Loop) :

            long start = System.currentTimeMillis();
            System.out.println("Using Loop : " + factorialIterative(5));
            //for(int i = 0 ; i <= 1000000000 ; i++){
            //    factorialIterative(10);
            //}
            long end = System.currentTimeMillis();
            System.out.println("Iterative : " + (end - start));


        // check performance of recursivity :

            long start2 = System.currentTimeMillis();
            System.out.println("Using Recursivity : " + FactorialRecursivity(5));
            //for(int i = 0 ; i <= 1000000000 ; i++){
            //    FactorialRecursivity(10);
            //}
            long end2 = System.currentTimeMillis();
            System.out.println("Iterative : " + (end2 - start2));


        // Test Recursivity 1 :

            TestOne();

        // Test Recursivity 2 :

            TestTwo();

        // Test Recursivity 3 (Up to Down) :

            fun(5);

        // Test Recursivity 4 (Down to Up):

            fun2(5);


        // Test Recursivity 5 (fibonacci):

            System.out.println(fib(7));
    }


    // Without recursivity :

    public int factorialIterative(int num){
        int result = num;
        for (int i = 1 ; i < num ; i++){
            result = result * (num - i);
        }
        return result;
    }



    // With Recursivity :

    public int FactorialRecursivity(int num){

        if(num >= 1){
            return num * FactorialRecursivity(num - 1);
        }else{
            return 1;
        }
    }


    // Recursivity test 1 :


        int count = 0;
        public void TestOne(){
            if(count < 5){ // base case
                System.out.println("Cat : " + count);
                count++;
                TestOne();
            }
        }


    // Recursivity test 2 :

        int countTwo = 0;
        public void TestTwo(){
            if(countTwo == 5){ // base case
                return;  // exits the method
            }else{
                System.out.println("Meow : " + (countTwo + 1));
                countTwo++;
                TestTwo();
            }
        }




    // Recursivity test 3 (Down to up) :


        public void fun2(int n){

            if(n < 1){
                return;
            }else{
                fun2(n - 1);
                System.out.println("# " + n);
            }
        }





    // Recursivity test 4 (Up to Down) :


        public void fun(int n){

            if(n < 1){
                return;
            }else{
                System.out.println("# " + n);
                fun(n - 1);
            }
        }



    // Recursivity test 5 (Down to up) fibonacci :


        public int fib(int n){  // 5
            if (n == 0 || n == 1){  // base case
                return n;
            }else{
                return fib(n-1)+fib(n-2);
            }
        }





    public static void main(String[] args){

        new Recursivity();
    }

}
