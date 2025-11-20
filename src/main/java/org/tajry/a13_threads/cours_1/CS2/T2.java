package org.tajry.a13_threads.cours_1.CS2;

public class T2 extends Thread{

    public static void afficher(){

        System.out.println(A.a);

    }


    @Override
    public void run() {
        afficher();
    }



}
