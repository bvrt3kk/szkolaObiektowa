public abstract class Osoba {
    // z klasy abstrakcyjnej nie można utworzyć obiektu tej klasy
    public String imie; // dostępne wszędzie
    private int wiek; // hermetyzacja, dostęp tylko w klasie

    // protected w tej klasie i klasach potomnych (w Javie w ramach pakietu)

    // brak modyfikatora dostępu - dostęp w pakiecie
    public Osoba() {
        imie = "";
        wiek = 0;
    }

    // przeciążanie konstruktora
    public Osoba(String imie, int wiek) {
        this.imie = imie;
        this.wiek = wiek;
    }

    public int getWiek() {
        return wiek;
    }

    public void setWiek(int wiek) {
        if(wiek < 0 || wiek > 120){
            this.wiek = 0;
        }
        this.wiek = wiek;
    }

    @Override
    public String toString() {
        return "Osoba{" +
                "imie='" + imie + '\'' +
                ", wiek=" + wiek +
                '}';
    }
}
