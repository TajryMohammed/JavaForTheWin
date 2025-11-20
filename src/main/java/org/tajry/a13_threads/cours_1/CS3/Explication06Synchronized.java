package org.tajry.a13_threads.cours_1.CS3;



class Counter {

    int count;

    public void increment(){
        count++;
    }

}



class Counter2 {

    int count;

    public synchronized void increment(){  
    }

}




public class Explication06Synchronized {

    public static void main(String[] args) {



        final Counter cnt = new Counter();  // for cas 1
        final Counter2 cnt2 = new Counter2(); // for cas 2




        // ------------ Cas 1 (Not Thread Safe) ------------ :

        Runnable obj1 = new Runnable() {
            @Override
            public void run() {


                for (int i = 0; i < 10000; i++) {
                    cnt.increment();
                }

            }
        };


        Runnable obj2 = new Runnable() {
            @Override
            public void run() {

                for (int i = 0; i < 10000; i++) {
                    cnt.increment();
                }

            }
        };


        Thread thread1 = new Thread(obj1);
        Thread thread2 = new Thread(obj2);


        thread1.start();
        thread2.start();

       

        try{
            thread1.join();
            thread2.join();
        }catch (Exception e){}

        System.out.println("Value of Incrementation (Cas 1) : " + cnt.count);



        // ------------ Cas 2 (Thread Safe) ------------ :


        

        Runnable obj3 = new Runnable() {
            @Override
            public void run() {


                for (int i = 0; i < 10000; i++) {
                    cnt2.increment();
                }

            }
        };


        Runnable obj4 = new Runnable() {
            @Override
            public void run() {

                for (int i = 0; i < 10000; i++) {
                    cnt2.increment();
                }

            }
        };


        Thread thread3 = new Thread(obj3);
        Thread thread4 = new Thread(obj4);


        thread3.start();
        thread4.start();

        try{
            thread3.join();
            thread4.join();
        }catch (Exception e){}


        System.out.println("Value of Incrementation (Cas 2): " + cnt2.count);


    }
}
