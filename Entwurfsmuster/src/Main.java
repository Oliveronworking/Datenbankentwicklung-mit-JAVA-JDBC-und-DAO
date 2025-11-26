// Main.java  (BlueJ-freundlich: alles sehr direkt)
public class Main {
    public static void main(String[] args) {
        WR r1 = new EUR2USD(1.08);
        WR r2 = new EUR2YEN(161.5);
        r1.setNext(r2);

        // Observer nur zur Demo
        r1.addObserver(new LogObserver());

        System.out.println(r1.umrechnen("EUR2USD", 100)); // 108.0
        System.out.println(r1.umrechnen("EUR2YEN", 100)); // 16150.0
        System.out.println(r1.umrechnen("USD2EUR", 100)); // -1.0 + Meldung
    }
}
