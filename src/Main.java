public class Main {
    public static void main(String[] args) {
        Osoba osoba = new Uczen("Amelia", 14, 11);
        System.out.println("Imię: " + osoba.imie);
        System.out.println("Wiek: " + osoba.getWiek());
        System.out.println(osoba);
        System.out.println("Liczba uczniów: " + Uczen.getLiczbaUczniow());
        Uczen uczen = new Uczen("Jadwiga", 16, 12);
        Uczen uczen2 = new Uczen("Janusz", 17, 13);
        System.out.println(uczen);
        System.out.println(uczen2);
        System.out.println("Liczba uczniów: " + Uczen.getLiczbaUczniow());
        Nauczyciel nauczycielMatematyki = new Nauczyciel("Eustachy", 72, "matematyka");
        System.out.println(nauczycielMatematyki);
        nauczycielMatematyki.wykonajDyzur();
        uczen2.wykonajDyzur(); // polimorfizm
    }
}