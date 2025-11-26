// FeePercentDecorator.java  (z.B. 0.5% Gebühr)
public class FeePercentDecorator extends WRDecorator {
    private double rate; // 0.005 = 0.5%

    public FeePercentDecorator(IUmrechnen inner, double rate) {
        super(inner);
        this.rate = rate;
    }

    public double umrechnen(String v, double b) {
        double res = inner.umrechnen(v, b);
        if (res >= 0) {
            res = res - (res * rate);
        }
        return res;
    }
}
