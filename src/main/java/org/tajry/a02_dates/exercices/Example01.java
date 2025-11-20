package org.tajry.a02_dates.exercices;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class Example01 {

    public static void main(String[] args) {
        example01();
    }


    static void example01(){




        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");

        Calendar calendar = new GregorianCalendar(1993,11,02);

        System.out.println(simpleDateFormat.format(calendar.getTime()));



    }


}
