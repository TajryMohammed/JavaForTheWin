package org.tajry.a13_threads.cours_1.CS2;

public class Ex {


    public static void main(String[] args) throws InterruptedException {

        T t1 = new T();

        t1.start();



        T2 t2 = new T2();

        t2.start();


        Object test = new Object();


        synchronized (test){

            test.wait(1105);
            System.out.println("Test " + A.a);
        }



    }

}
