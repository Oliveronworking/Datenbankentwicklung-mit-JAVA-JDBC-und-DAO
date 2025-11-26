// ConversionEvent.java
public class ConversionEvent {
    public double betragIn;
    public String variante;
    public double betragOut;
    public long zeit;

    public ConversionEvent(double in, String v, double out) {
        betragIn = in;
        variante = v;
        betragOut = out;
        zeit = System.currentTimeMillis();
    }
}
