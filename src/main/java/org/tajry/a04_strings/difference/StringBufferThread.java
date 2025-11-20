package org.tajry.a04_strings.difference;

public class StringBufferThread extends Thread {

    private StringBuffer stringBuffer;

    public StringBufferThread(StringBuffer stringBuffer){
        this.stringBuffer = stringBuffer;
    }


    @Override
    public void run() {

        for (int i = 0; i < 100000; i++) {
            stringBuffer.append('A');
        }

    }
}
