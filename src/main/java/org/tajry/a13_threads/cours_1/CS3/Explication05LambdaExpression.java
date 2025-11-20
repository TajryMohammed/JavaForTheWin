package org.tajry.a13_threads.cours_1.CS3;




public class Explication05LambdaExpression {

    public static void main(String[] args) {

      

        Runnable obj1 = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 10; i++) {
                    System.out.println("hi");
                }
            }
        };

        Runnable obj2 = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 10; i++) {
                    System.out.println("hello");
                }
            }
        };



        // Make Threads :

        Thread thread1 = new Thread(obj1);
        Thread thread2 = new Thread(obj2);

        // Start the Threads :

        thread1.start();
        thread2.start();








    }


}