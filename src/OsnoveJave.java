public class OsnoveJave {
 public static void main(String[] args) {
        byte a = 55;
        int b = 454;
        long c = 121312L;

        float d = 3.14f;
        double e = 3.14;
        //znakovni
        char f = 'a';
        char g = '\u0042';

        //boolean
        boolean h = true;
        boolean i = false;
      //  System.out.println(g);

        int baze = 5;
        int algoritmi = 4;
        int praktikum = 3;
        int osnove = 3;

        // int prosjek = (baze + algoritmi + praktikum + osnove)/4;   //3,75 - rezultat: 3
     //    double prosjek = (baze + algoritmi + praktikum + osnove)/4;   //3,75 - rezultat: 3.0
        double prosjek = (double)(baze + algoritmi + praktikum + osnove)/4;   //3,75 - rezultat: 3.0
        System.out.println("Prosjek: " + prosjek);

        System.out.println("Broj PI: " + Math.PI);
        System.out.println("Kvadriranje brojem 2: " + Math.pow(baze, 2));
        System.out.println("Kvadriranje brojem 2: " + Math.pow(baze, 6));
        System.out.println("Korijen određenog broja: " + Math.sqrt(550));
        System.out.println("Korijen određenog broja: " + Math.sqrt(b));
        System.out.println("Korijen određenog broja: " + Math.sqrt(a));
        System.out.println("Korijen određenog broja: " + Math.sqrt(4156));



















      }
 }

