import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] brojevi = new int[5];
        //Prvi element uvijek ima index 0
        brojevi[0] = 2;
        brojevi[1] = 3;
        brojevi[2] = 35;
        brojevi[3] = 73;
        brojevi[4] = 39;
//        brojevi[5]=3;
        System.out.println(brojevi[2]);//Naziv polja + index
        for (int i : brojevi) {
            //Printat će defaultne vrijednosti koje su za int 0 ako samo deklariramo
            System.out.println(i);

        }
        Arrays.sort(brojevi); //Metoda za SORTIRANJE Polja
//        Arrays.fill(brojevi, 3);//Za punjenje vrijednostima ,ovo će biti vrijednost 3
        //S običnom FOR petljom od indexa 0 i printa brojevi [i]
        for (int i = 0; i < 5; i++) {
            System.out.println(brojevi[i]);
        }
        //Najbolja opcija s metodom length za običnu FOR petlju
        for (int i = 0; i < brojevi.length; i++) {
            System.out.println(brojevi[i]);
        }

        //Ispisati element polja unatrag korištenjem petlje for
        for (int i = brojevi.length - 1; i >= 0; i--) {
            System.out.println(brojevi[i]);
        }

    }
}