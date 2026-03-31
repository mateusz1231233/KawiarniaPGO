public class ProduktMenu {
    // Te rzeczy sa prywatne(tak samo jak na ćwiczeniach było w przykladzie z rowerami)
    private String kod;
    private String nazwa;
    private double cena;
    private String kategoria;

    // Ile w sumie produktow stworzylismy
    private static int liczbaProduktow = 0;

    public ProduktMenu(String kod, String nazwa, double cena, String kategoria) {
        this.kod = kod;
        this.nazwa = nazwa;
        this.cena = cena;
        this.kategoria = kategoria;
        // Jak robimy nowy produkt, licznik rosnie o 1
        liczbaProduktow++;
    }

    // Sprawdza cene
    public double getCena() {
        return cena;
    }

    // Pokazuje ile produktow jest w menu
    public static int getLiczbaProduktow() {
        return liczbaProduktow;
    }

    // Jak wypisac produkt na ekranie
    public String toString() {
        return nazwa + " [" + kod + "] - cena: " + cena + " zl";
    }

    // Sprawdza czy dwa produkty sa takie same po ich kodzie
    public boolean equals(Object o) {
        ProduktMenu inny = (ProduktMenu) o;
        return this.kod.equals(inny.kod);
    }
}