public class KlasaString {
    public static void main(String[] args) {
        String proba = "Danas je srijeda na predavanju";
        System.out.println("Veličina stringa je izračunata metodom length za String :" + proba.length());
        System.out.println("Znak na indexu 3 (Pozicija 4 ubiti ) je:" + proba.charAt(3));
        System.out.println("Index gdje  se nalazi znak n je:" + proba.indexOf('n'));
        System.out.println("Završava li s (vraća boolean ):" + proba.endsWith("asd"));
        System.out.println("Ispiši od indexa 2 pa dalje s SUBSTRING:" + proba.substring(2));
        System.out.println("Ispiši od indexa 2 pa do indexa 8 s SUBSTRING:" + proba.substring(3, 10));

        //Provjera dali su 2 stringa jednaka

        String rijec = "Perica";
        String rijec1 = "Perica";
        String rijec2 = new String("Perica");
        System.out.println(rijec == rijec1); //TRUE zbog String pool koncepta
        System.out.println(rijec == rijec2); //False  ako se koristi riječ NEW
        System.out.println(rijec.equals(rijec1)); //TRUE


    }

}
