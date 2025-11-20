package org.tajry.a13_threads.cours_1.CS3;


public class Explication07waitNotify {

    public static void main(String[] args) {

        final ThreadWork tw = new ThreadWork();



        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    tw.workOne();
                }catch (Exception e){}
            }
        });



        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    tw.workTwo();
                }catch (Exception e){}
            }
        });


      

        t1.start();
        t2.start();



    }
}



class ThreadWork {

    Names name = new Names();

    public void workOne() throws Exception{

        synchronized (name){
            System.out.println("Entered Name : ");
            name.wait(); 
            System.out.println(name.threadName);

        }
    }



    public void workTwo() throws Exception{

        synchronized (name){  
            Thread.sleep(2000);
            name.threadName = Thread.currentThread().getName();
            name.notify(); 
        }
    }


}







// class store thread name :
class Names {

    String threadName;

}



