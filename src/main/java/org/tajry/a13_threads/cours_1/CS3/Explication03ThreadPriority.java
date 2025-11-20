package org.tajry.a13_threads.cours_1.CS3;



class E extends Thread{

    public void run(){
        try{
            Thread.sleep(1000);  
        }catch (Exception e){}
        for (int i=0 ; i<10 ; i++){
            System.out.println("hi");




        }
    }

}


class F extends Thread{

    public void run(){
        for (int i=0 ; i<10 ; i++){
            System.out.println("hello");
        }
    }

}


public class Explication03ThreadPriority {

    public static void main(String[] args) throws InterruptedException {


        E obj1 = new E();
        F obj2 = new F();

       


        System.out.println("-------------------- Before Changing Priority --------------------");

        System.out.println("The First Object Priority is : " + obj1.getPriority());
        System.out.println("The Second Object Priority is : " + obj2.getPriority());


        /*    Setting new Priorities to every single our Thread  */

        obj1.setPriority(1);  // method 1
        obj2.setPriority(Thread.MAX_PRIORITY);  // method 2



        System.out.println("-------------------- After Changing Priority --------------------");

        System.out.println("The First Object Priority is : " + obj1.getPriority());
        System.out.println("The Second Object Priority is : " + obj2.getPriority());



        System.out.println("-------------------- Result --------------------");

        obj1.start();

        obj2.start();



    }



}
