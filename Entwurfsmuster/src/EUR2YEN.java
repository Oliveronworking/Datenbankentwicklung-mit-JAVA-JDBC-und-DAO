// EUR2YEN.java
public class EUR2YEN extends WR {
    private double faktor;

    public EUR2YEN(double faktor) { this.faktor = faktor; }

    public boolean zustaendig(String v) { return v != null && v.equalsIgnoreCase("EUR2YEN"); }
    public double getFaktor() { return faktor; }
}
