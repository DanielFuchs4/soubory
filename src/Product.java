public class Product {
    private int id;
    private String nazev;
    private double cena;
    private int pocet;

    // Konstruktor se všemi atributy [cite: 30]
    public Product(int id, String nazev, double cena, int pocet) {
        this.id = id;
        this.nazev = nazev;
        this.cena = cena;
        this.pocet = pocet;
    }

    // Gettery [cite: 30]
    public int getId() { return id; }
    public String getNazev() { return nazev; }
    public double getCena() { return cena; }
    public int getPocet() { return pocet; }

    @Override
    public String toString() {
        return String.format("ID: %d | Název: %s | Cena: %.2f | Ks: %d",
                id, nazev, cena, pocet);
    }
}
