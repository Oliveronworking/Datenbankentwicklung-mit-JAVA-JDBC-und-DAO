// EuroOutFixedFeeDecorator.java  (5€ nur bei EUR -> X)
public class EuroOutFixedFeeDecorator extends WRDecorator {
    public EuroOutFixedFeeDecorator(IUmrechnen inner) { super(inner); }

    public double umrechnen(String v, double b) {
        double res = inner.umrechnen(v, b);
        if (res >= 0 && v != null && v.toUpperCase().startsWith("EUR2")) {
            res = res - 5.0;
        }
        return res;
    }
}
