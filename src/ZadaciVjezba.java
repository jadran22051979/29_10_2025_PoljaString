import java.util.Scanner;

import static java.lang.System.exit;

public class ZadaciVjezba {

//    Zadatak 1: Domaće istraživanje ostalih metoda rada sa Stringom: https://www.w3schools.com/java/ref_string_replace.asp
//    Zadatak 2: Napišite program koji ispisuje je li uneseni broj savršen ili ne. Zatražite korisnika unos broja ili interval brojeva koji želi provjeriti. Savršen broj je broj koji je jednak zbroju svojih djelitelja (bez njega samoga). Npr. 6 (1 + 2 + 3 = 6)
//    Zadatak 3: Napišite program koji traži unos godine i ispisuje je li ta godina prijestupna ili ne.
//    Godina je prijestupna ako je djeljiva sa 4, nije djeljiva sa 100, osim ako je djeljiva sa 400.


    //Zadatak savršeni broj
//    public static void main(String[] args) {
//        int broj = 0;
//        Scanner sc = new Scanner(System.in);
//        // Unos broja
//        System.out.println("Unesite broj za provjeru savršenog broja: ");
//        broj = Integer.parseInt(sc.nextLine());
//
//        int suma = 0;
//
//        for (int i = 1; i <= broj / 2; i++) {
//            if (broj % i == 0) {
//                suma += i;
//            }
//        }
//
//        if (suma == broj) {
//            System.out.println(broj + " je savršen broj.");
//        } else {
//            System.out.println(broj + " nije savršen broj.");
//        }
//
//        sc.close();
//    }

    //Zadatak prijestupna godina

    public static void main(String[] args) {

        //Unos godine
        System.out.println("Unesite godinu za provjeru da li je prijestupna godina: ");
        Scanner sc = new Scanner(System.in);
        int unesenaGodina = Integer.parseInt(sc.nextLine());
        if (unesenaGodina <= 0) {
            System.out.println("Unijeli ste negativnu godinu ili jednakoj 0!Molimo unesite godinu veću od 0 !Program se prekida");
            exit(0);
        }

        // Provjera uvjeta  za prijestupnu godinu
        if ((unesenaGodina % 400 == 0)
                || ((unesenaGodina % 4 == 0) && (unesenaGodina % 100 != 0))) {

            // Ako su uvjeti zadovoljeni
            System.out.println(unesenaGodina + "\t :je prijestupna godina");
        } else {
            System.out.println(unesenaGodina + "\t : nije prijestupna godina");
        }
    }
}
