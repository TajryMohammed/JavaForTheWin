package org.tajry.a13_threads.cours_1.CS2;

public class T extends Thread{


    public static void modifier(){

        try{
            Thread.sleep(1000);

        }catch(Exception e){
            System.out.println("e" + e.getMessage());
        }

        A.a = 200;

    }


    @Override
    public void run() {
        modifier();
    }
}
