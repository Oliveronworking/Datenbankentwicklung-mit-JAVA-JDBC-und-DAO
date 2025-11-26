// WR.java  (Template Method + einfache Chain)
import java.util.ArrayList;
import java.util.List;

public abstract class WR implements IUmrechnen {
    private WR next; // nächstes Kettenglied
    private List<WRObserver> observers = new ArrayList<WRObserver>();

    public void setNext(WR next) { this.next = next; }

    // Observer-Teil sehr einfach gehalten
    public void addObserver(WRObserver o) { observers.add(o); }
    public void removeObserver(WRObserver o) { observers.remove(o); }
    protected void notifyAll(ConversionEvent e) {
        for (int i = 0; i < observers.size(); i++) {
            observers.get(i).onConverted(e);
        }
    }

    // Template-Methode: nur Multiplikation; Faktor/Zuständigkeit kommen aus Unterklasse
    public double umrechnen(String variante, double betrag) {
        if (zustaendig(variante)) {
            double out = betrag * getFaktor();
            notifyAll(new ConversionEvent(betrag, variante, out));
            return out;
        } else if (next != null) {
            return next.umrechnen(variante, betrag);
        } else {
            // ganz simple Fehlerbehandlung
            System.out.println("Keine Zuständigkeit für: " + variante);
            return -1.0;
        }
    }
}
