package org.tajry.a13_threads.cours_1.CS2;

public class Test extends Thread{


    @Override
    public void run() {
        System.out.println("Name of thread : ");
    }

    public Test(){

    }



    public static void main(String[] args) {

        Test t = new Test();

        t.start();

    }

}
