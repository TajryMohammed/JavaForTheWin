package org.tajry.a04_strings.difference;

/* ici on va voir la difference entre StringBuffer et StringBuilder dans les threads safty*/

public class Difference {

    public static void main(String[] args) throws InterruptedException {


        StringBuffer stringBuffer = new StringBuffer();
        Thread t1 = new StringBufferThread(stringBuffer);
        Thread t2 = new StringBufferThread(stringBuffer);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("StringBuffer length : " + stringBuffer.length());


        StringBuilder stringBuilder = new StringBuilder();

        Thread t3 = new StringBuilderThread(stringBuilder);
        Thread t4 = new StringBuilderThread(stringBuilder);
        t3.start();
        t4.start();
        t3.join();
        t4.join();

        System.out.println("StringBuilder length : " + stringBuilder.length());







    }



}
