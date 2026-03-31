public class KlientKawiarni {
    private int idKlienta;
    private String imie;
    private String nazwisko;
    private String email;

    public KlientKawiarni(int id, String im, String naz, String em) {
        this.idKlienta = id;
        this.imie = im;
        this.nazwisko = naz;
        this.email = em;
    }

    // Wyswietlenia imiona i nazwiska razem
    public String getPelneDane() {
        return imie + " " + nazwisko;
    }

    public String toString() {
        return "Klient: " + imie + " " + nazwisko + " (" + email + ")";
    }
}