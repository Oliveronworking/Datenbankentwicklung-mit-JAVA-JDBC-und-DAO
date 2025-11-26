// EUR2USD.java  (einfach: fixer Faktor per Konstruktor)
public class EUR2USD extends WR {
    private double faktor;

    public EUR2USD(double faktor) { this.faktor = faktor; }

    public boolean zustaendig(String v) { return v != null && v.equalsIgnoreCase("EUR2USD"); }
    public double getFaktor() { return faktor; }
}
