// LogObserver.java
public class LogObserver implements WRObserver {
    public void onConverted(ConversionEvent e) {
        System.out.println("[LOG] " + e.variante + " " + e.betragIn + " -> " + e.betragOut + " @ " + e.zeit);
    }
}
