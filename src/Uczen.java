public class Uczen extends Osoba implements Dyzurny{
    // Uczen jest klasa potomna klasy bazowej Osoba
    // (dziedziczenie)
    private int nrUcznia;
    private static int liczbaUczniow;
    // static pole KLASY a NIE OBIEKTU

    public Uczen() {
        liczbaUczniow++;
        nrUcznia = liczbaUczniow;
    }

    public Uczen(String imie, int wiek) {
        super(imie, wiek);
        liczbaUczniow++;
        nrUcznia = liczbaUczniow;
    }

    public Uczen(String imie, int wiek, int nrUcznia) {
        super(imie, wiek); // wywołanie konstruktora klasy bazowej
        this.nrUcznia = nrUcznia;
        liczbaUczniow++;
    }

    public int getNrUcznia() {
        return nrUcznia;
    }

    public void setNrUcznia(int nrUcznia) {
        this.nrUcznia = nrUcznia;
    }

    public static int getLiczbaUczniow() {
        return liczbaUczniow;
    }

    public static void setLiczbaUczniow(int liczbaUczniow) {
        Uczen.liczbaUczniow = liczbaUczniow;
    }

    @Override
    public String toString() {
        return "Uczen: " +
                "Imie: " + imie +
                " Wiek: " + getWiek() +
                " nrUcznia: " + nrUcznia;
    }

    @Override
    public void wykonajDyzur() {
        System.out.println("Ścieru ścieru");
    }
}
