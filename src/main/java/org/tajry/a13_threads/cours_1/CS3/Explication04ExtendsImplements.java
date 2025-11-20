package org.tajry.a13_threads.cours_1.CS3;



class G implements Runnable{

    public void run(){
        try{
            Thread.sleep(1000);   // make this thread to wait 1 second = 1000 millisecond
        }catch (Exception e){}
        for (int i=0 ; i<10 ; i++){
            System.out.println("hi");
        }
    }

}


class H implements Runnable{

    public void run(){
        for (int i=0 ; i<10 ; i++){
            System.out.println("hello");
        }
    }

}

public class Explication04ExtendsImplements {


    public static void main(String[] args) {

        // Create objects as we have already seen :

            Runnable obj1 = new G();  // polymorphism way
            H obj2 = new H();   // normal way

        /*
            Notice : we cannot do start() method, because the interface
                     'Runnable' doesn't have the start() method:

                     objX.start() // not correct
        */


        // to initiate the Thread we should do that :

            // 1 - Create object from the (Thread Class), that put the Object on its Constructor
            //     [and remember : the Thread class Constructors has Different Parameters 'CS1/Cas1n02'] :

            Thread thread1 = new Thread(obj1);
            Thread thread2 = new Thread(obj2);

            // 2 - now we can start() the Threads :

            thread1.start();
            thread2.start();

    }



}
