package week13.task10;

public class Main {
    public static void main(String[] args) {
        NavigationFacade nav = new NavigationFacade(new FastestTimeRouting());
        nav.startNavigation("SDU Campus", "Airport");

        System.out.println("\nMid-trip strategy change:");
        nav.swapStrategy(new AvoidTollsRouting(), "Kaskelen Junction");

        System.out.println("\nAnother swap:");
        nav.swapStrategy(new ShortestDistanceRouting(), "Ring Road East");
    }
}

