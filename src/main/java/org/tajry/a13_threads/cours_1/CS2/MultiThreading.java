package org.tajry.a13_threads.cours_1.CS2;

import java.lang.Thread;


// Thread()
// Thread(Stirng s)
// Thread(Runnable r)
// Thread(Runnable r, Stirng s)



public class MultiThreading extends Thread{

    int threadNumber;


    public MultiThreading(int threadNumber){
        this.threadNumber = threadNumber;
    }

        @Override
        public void run(){
            for (int i=1; i<=5 ; i++){
                System.out.println("Thread N :" + threadNumber +"\t" + i);
                //System.out.println(Thread.currentThread().getName());
                try{
                    Thread.sleep(1);
                }catch (Exception e){
                    System.out.println("Error : " + e.getMessage());
                }

            }
        }


    public static void main(String[] args) throws InterruptedException {

     

        for (int i=0 ; i<5 ; i++){
            MultiThreading obj = new MultiThreading(i);
            obj.start();
            obj.join();
        }



    }

}
