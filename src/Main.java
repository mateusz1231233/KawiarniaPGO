public class Main {
    public static void main(String[] args) {
        // 1. Tworzymy kilka rzeczy do jedzenia i picia
        ProduktMenu p1 = new ProduktMenu("K-01", "Espresso", 9.0, "kawa");
        ProduktMenu p2 = new ProduktMenu("K-02", "Cappuccino", 13.5, "kawa");
        ProduktMenu p3 = new ProduktMenu("D-01", "Sernik", 16.0, "deser");

        // 2. Tworzymy klienta
        KlientKawiarni k1 = new KlientKawiarni(100, "Julia", "Mazur", "j.mazur@mail.pl");

        // 3. Robimy zamówienie i dodajemy produkty do koszyka
        Zamowienia z1 = new Zamowienia(k1);
        z1.dodajProdukt(p1);
        z1.dodajProdukt(p2);
        z1.dodajProdukt(p3);

        // 4. Wypisujemy wszystko na ekran
        System.out.println(k1.toString());
        System.out.println(z1.toString());
        System.out.println("Łączna cena: " + z1.policzWartosc() + " zł");

        System.out.println("Wszystkich produktów w systemie: " + ProduktMenu.getLiczbaProduktow());

        z1.oznaczJakoOplacone();
        System.out.println("Po zapłaceniu: " + z1.toString());
    }
}