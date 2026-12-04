package week14.task20;

public class Main {
    public static void main(String[] args) {
        InventoryLookup lookup = new RemoteInventoryProxy();
        StockStatus status = lookup.checkAvailability("LAPTOP-14");
        System.out.println("Unmarshaled: " + status);
    }
}

