package org.tajry.a13_threads.cours_1.CS1;


public class Cas1n02 extends Thread{

    @Override
    public void run(){
        System.out.println("Mahmoud Tajry");
    }


    public static void main(String[] args) {

        Cas1n02 r1 = new Cas1n02();
        r1.start();

    }

}
