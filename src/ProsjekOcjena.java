import java.util.Scanner;

import static java.lang.System.exit;

//Zadatak 3: Unijeti u program broj ocjena po želji, ispisati prosjek ocjena. (int brojOcjena = Integer.parseInt(sc.nextLine());)
//  1. korak -> tražiti od korisnika koliko ocjena želi unijeti
//2. korak -> kreirati polje na temelju unesenog broja
//3. korak -> pomoću petlje for proći kroz očekivani broj unosa ocjena
//4. korak -> pri svakoj vrtnji petlje for tražiti od korisnika da unese ocjenu po ocjenu
//svaku ocjenu speramamo u određeni index polja
//prilikom čega zbrajamo ocjenu po ocjenu u zasebnu varijablu
//5. korak -> računamo i iispisujemo prosjek

public class ProsjekOcjena {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Unesite koliko ocjena želite unijeti");
        int brojOcjena = Integer.parseInt(sc.nextLine());
        double suma = 0.0;

        int[] brojevi = new int[brojOcjena];
        for (int i = 0; i < brojevi.length; i++) {
            if (i == 0) {
                System.out.println("Molimo unesite prvu ocjenu ocjenu");
            }

            brojevi[i] = Integer.parseInt(sc.nextLine());
            if (brojevi[i] < 0) {
                System.out.println("Molimo unesite  ocjenu Veću od 0");
                exit(0);
            } else if (brojevi[i] > 5) {
                System.out.println("Molimo unesite  ocjenu Manju od 5");
                exit(0);
            } else {
                System.out.println("Molimo unesite slijedeću ocjenu:");

            }
            suma += brojevi[i];


        }
        System.out.println("Prosjek ocjena je:" + (suma / brojOcjena));
    }
}
