package model;

import java.time.LocalDateTime;

public class Vrijeme {
    public static void main(String[] args) {

        LocalDateTime dt = LocalDateTime.now();
   System.out.println("Dan: " + dt.getDayOfWeek());
   System.out.println("Mjesec: " + dt.getMonth());
   System.out.println("Sat: " + dt.getHour());
   System.out.println("Trenutno vrijeme: " + dt);

    }


}


