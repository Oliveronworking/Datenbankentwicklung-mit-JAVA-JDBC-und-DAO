// EUR2USDBuilder.java  (einfacher Konfigurator)
public class EUR2USDBuilder {
    private double faktor = 1.0;
    private WR next = null;

    public void setFaktor(double f) { faktor = f; }
    public void setNext(WR n) { next = n; }

    public EUR2USD build() {
        EUR2USD node = new EUR2USD(faktor);
        if (next != null) node.setNext(next);
        return node;
    }
}
