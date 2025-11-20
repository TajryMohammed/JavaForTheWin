package org.tajry.a13_threads.cours_1.CS3;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Explication08ExecutorService {

    public static void main(String[] args) {

        ExecutorService myExecServ = Executors.newFixedThreadPool(2); 
        ThreadWorkExecutor twe = new ThreadWorkExecutor();

        Thread t1 = new Thread(twe);
        Thread t2 = new Thread(twe);
        Thread t3 = new Thread(twe);
        Thread t4 = new Thread(twe);
        Thread t5 = new Thread(twe);

        ArrayList<Thread> myThreadlist = new ArrayList<Thread>();
        myThreadlist.add(t1);
        myThreadlist.add(t2);
        myThreadlist.add(t3);
        myThreadlist.add(t4);
        myThreadlist.add(t5);


        for(Thread t : myThreadlist){
            myExecServ.submit(t); 
        }

    }
}


class ThreadWorkExecutor implements Runnable{

    



    @Override
    public void run() {

        System.out.println(Thread.currentThread().getName());

        try{
            Thread.sleep(2000);


        }catch (Exception e){}


    }



}
