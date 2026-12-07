public class OsnoveJave {

    public static void main(String[] args) {

        byte a = 55;
        int b = 454;
        long c = 123456L;
        float d = 3.14f;
        double e = 3.14;
        char f = 'a';
        char g = '\u0067';
        boolean h = true;
        boolean i = false;
        byte j = -4;
        double k = -4.12;

        // System.out.println(g);

        int baze = 5;
        int algoritmi = 4;
        int praktikum = 3;
        int osnove = 3;

        //int prosjekt = (baze + algoritmi + praktikum + osnove) / 4;
        //double prosjek = (baze + algoritnu + praktikum + osnove)/ 4; //3,75 - rezultat; 3.0
        double prosjek = (double) (baze + algoritmi + praktikum + osnove) / 4; //3,75

        System.out.println("Prosjek" + prosjek);

        System.out.println("broj PI: " +Math.PI);

        System.out.println("Kvadriranje brojem 2 " +Math.pow(baze, 2));

        System.out.println("Kvadriranje brojem 4 " +Math.pow(baze, 4));

        System.out.println("Korijen određenog broja " +Math.sqrt(b));

        System.out.println("zaokruživanje vrijenosti" +Math.round( d));

        System.out.println("ispis apsolutne vrijenosti" +Math.abs( j));

        System.out.println("ispis zaokruzivanja apsolutne vrijenosti" +Math.abs(Math.round(k)));

    }
}
