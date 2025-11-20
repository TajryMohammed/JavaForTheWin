package org.tajry.a13_threads.cours_1.CS3;


class C extends Thread{

    public void run(){
        for (int i=0 ; i<100 ; i++){
            System.out.println("hi");
        }
    }

}


class D extends Thread{

    public void run(){
        for (int i=0 ; i<100 ; i++){
            System.out.println("hello");
        }
    }

}



public class Explication02 {

    public static void main(String[] args) {

        C obj1 = new C();
        D obj2 = new D();

        obj1.start();
        obj2.start();



    }

}
