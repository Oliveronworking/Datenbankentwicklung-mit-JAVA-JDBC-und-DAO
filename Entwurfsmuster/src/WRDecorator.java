// WRDecorator.java  (keine Vererbungskniffe, nur Durchreichen)
public abstract class WRDecorator extends WR {
    protected IUmrechnen inner;

    public WRDecorator(IUmrechnen inner) { this.inner = inner; }

    public boolean zustaendig(String v) { return inner.zustaendig(v); }
    public double getFaktor() { return inner.getFaktor(); }
    public double umrechnen(String v, double b) { return inner.umrechnen(v, b); }
}
