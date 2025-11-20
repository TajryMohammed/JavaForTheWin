package org.tajry.a02_dates;


import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class Main {

    public static void main(String[] args) {


        /* ----------------------------------------- Methode 1 ----------------------------------------- */
        /* --------------------------------------------------------------------------------------------- */


            Calendar calendar = Calendar.getInstance();

            calendar.set(1993,11,02);

            System.out.println(calendar.getTime());



        // ---------------------------------------- les differents format Date ----------------------------------------


        /*
         Symbole | Signification                                   | Exemple (pour le 11 novembre 2025, mardi, 15:45:09)
        ---------------------------------------------------------------------------------------------------------------
         G       | Ère                                             | AD
         y       | Année                                           | 2025 / 25
         Y       | Année de la semaine (Week year)                 | 2025
         M       | Mois                                            | 11, nov., novembre
         w       | Semaine dans l’année                            | 46
         W       | Semaine dans le mois                            | 2
         D       | Jour dans l’année                               | 315
         d       | Jour du mois                                    | 11
         F       | Jour de la semaine dans le mois                 | 2 (ex. 2e mardi du mois)
         E       | Jour de la semaine                              | mar., mardi
         u       | Numéro du jour dans la semaine (1=lundi,7=dim.) | 2
         a       | Indicateur AM/PM                                | PM
         H       | Heure (0–23)                                    | 15
         k       | Heure (1–24)                                    | 15
         K       | Heure (0–11, format 12h)                        | 3
         h       | Heure (1–12, format 12h)                        | 3
         m       | Minutes                                         | 45
         s       | Secondes                                        | 9
         S       | Millisecondes                                   | 123
         z       | Fuseau horaire (nom général)                    | CET, Central European Time
         Z       | Fuseau horaire (décalage RFC 822)               | +0100
         X       | Fuseau horaire ISO 8601                         | +01, +0100, +01:00
        ---------------------------------------------------------------------------------------------------------------
        */

        // example 1 :

            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEEEE dd/MM/yyyy");

            System.out.println(simpleDateFormat.format(calendar.getTime()));


        // example 2 :

            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("EEEE dd MMMM yyyy 'à' HH:mm:ss Z");
            System.out.println(simpleDateFormat2.format(calendar.getTime()));

            // ou bien

            System.out.println(simpleDateFormat2.format(new Date()));



        /* ----------------------------------------- Methode 2 ----------------------------------------- */
        /* --------------------------------------------------------------------------------------------- */


            Calendar calendar2 = new GregorianCalendar(1993,11 ,02);

            calendar2.get(GregorianCalendar.DAY_OF_MONTH);
            calendar2.get(GregorianCalendar.HOUR_OF_DAY);


            SimpleDateFormat sdf2 = new SimpleDateFormat("EEEEE dd/MM/yyyy");
            System.out.println(sdf2.format(calendar2.getTime()));

    }

}
