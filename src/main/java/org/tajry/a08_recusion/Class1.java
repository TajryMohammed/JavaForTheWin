package org.tajry.a08_recusion;

public class Class1 {

    


    /* --------------------------------------- Example 1 (Factorial) --------------------------------------- */


                public static int factorial(int n){

                    if(n == 0){
                        return 1;
                    }else{
                        return n*factorial(n-1);
                    }
                }


    /* --------------------------------------- Example 2 --------------------------------------- */


                public static void display(int n){

                    if(n < 1){
                        return; // exit the programme
                    }else{

                        System.out.println("\tn : " + n);
                        display(n - 1);
                        System.out.println("\tRn : " + n);

                    }
                }


    /* --------------------------------------- Example 3 --------------------------------------- */

        

                public static int sum(int x){

                    int s = 0;

                    if (x == 1){
                        return x;
                    }else{
                        s = x + sum(x-1);
                        return s;
                    }
                }


    /* --------------------------------------- Example 4 --------------------------------------- */


                public static int loop(int n){

                    int s = 0;
                    for (int i=1 ; i<=n ; i++){
                        s = s + i;
                    }
                    return s;
                }





    /* --------------------------------------- Example 5 --------------------------------------- */


                public static int fact1(int n){

                    if(n<=1){
                        return 1;
                    }else{
                        return n * fact2(n - 1);
                    }
                }

                public static int fact2(int n){

                    if(n<=1){
                        return 1;
                    }else{
                        return n * fact1(n -1);
                    }
                }


    /* --------------------------------------- Example 6 --------------------------------------- */

                public static void print(int a){
                    if (a < 1) {
                        return;
                    }else{
                        System.out.println("\ta : " + a);
                        print(a/2);
                    }
                }


    /* --------------------------------------- Example 7 --------------------------------------- */

                public static void print2(int a){
                    if (a < 1) {
                        return;
                    }else{
                        System.out.println("\ta : " + a);
                        print(a/2);
                        System.out.println("\t\ta: " + a);
                    }
                }


    /* --------------------------------------- Example 8 --------------------------------------- */

                /*   1 + (   1  + ( 1 + () ) )  */

                public static int print3(int a){
                    if (a < 1) {
                        return 0;
                    }else{
                        return 1 + print3(a/2);
                    }
                }



    /* --------------------------------------- Example 9 --------------------------------------- */
                
                static int d = 1; // this static variable can be initialized once

                public static void count(int n){

                    System.out.println("n : " + n);
                    System.out.println("d : " + d);
                    d++;

                    if(n > 1){
                        count(n-1);
                    }
                    System.out.println("d : " + d);

                }





    public static void main(String[] args) {

        /* Example 1 */

            System.out.println("Example 1 : " + factorial(5));


        /* Example 2 */

            System.out.println("Example 2 :");
            display(5);


        /* Example 3 */

            System.out.println("Example 3 : " + sum(5));



        /* Example 4 */

            System.out.println("Example 4 : " + loop(5));



        /* Example 5 */

            System.out.println("Example 5 : " + fact1(5));


        /* Example 6 */

            System.out.println("Example 6 : ");
            print(6);


        /* Example 7 */

            System.out.println("Example 7 : ");
            print2(8);


        /* Example 8 */

            System.out.println("Example 8 : ");
            System.out.println(print3(6));


        /* Example 8 */

            System.out.println("Example 9 : ");
            count(3);

    }
}
