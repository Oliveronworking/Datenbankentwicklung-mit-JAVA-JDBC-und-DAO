// SammelumrechnungAdapter.java
public class SammelumrechnungAdapter implements ISammelumrechnung {
    private IUmrechnen rechner;
    public SammelumrechnungAdapter(IUmrechnen r) { this.rechner = r; }

    public double sammelumrechnen(double[] betraege, String variante) {
        double summe = 0.0;
        for (int i = 0; i < betraege.length; i++) {
            summe = summe + rechner.umrechnen(variante, betraege[i]);
        }
        return summe;
    }
}
