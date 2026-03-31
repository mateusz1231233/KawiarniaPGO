import java.util.ArrayList;

public class Zamowienia {
    private int numerZamowienia;
    private KlientKawiarni klient;
    private ArrayList<ProduktMenu> koszyk; // To jest nasza lista zakupów
    private boolean czyZaplacone = false;

    // Każde zamówienie ma wyższy numer
    private static int licznikNumerow = 1;

    public Zamowienia(KlientKawiarni k) {
        this.numerZamowienia = licznikNumerow;
        licznikNumerow++; // Zwiększamy numer dla następnego zamówienia
        this.klient = k;
        this.koszyk = new ArrayList<>(); // Na początku koszyk jest pusty
    }

    //Wwrzucić coś do koszyka
    public void dodajProdukt(ProduktMenu p) {
        koszyk.add(p);
    }

    // Sumuje
    public double policzWartosc() {
        double suma = 0;
        for (ProduktMenu p : koszyk) {
            suma = suma + p.getCena();
        }
        return suma;
    }

    public void oznaczJakoOplacone() {
        this.czyZaplacone = true;
    }

    // Podsumowanie zamówienia
    public String toString() {
        String status = "DO ZAPŁATY";
        if (czyZaplacone) {
            status = "OPŁACONE";
        }
        return "Zamówienie nr " + numerZamowienia + " | Klient: " + klient.getPelneDane() + " | Status: " + status;
    }
}
