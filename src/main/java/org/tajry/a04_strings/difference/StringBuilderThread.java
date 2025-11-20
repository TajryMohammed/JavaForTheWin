package org.tajry.a04_strings.difference;

public class StringBuilderThread extends Thread {

    private StringBuilder stringBuilder;

    public StringBuilderThread(StringBuilder stringBuilder){
        this.stringBuilder = stringBuilder;
    }

    @Override
    public void run() {

        for (int i = 0; i < 100000; i++) {
            stringBuilder.append('A');
        }

    }
}
