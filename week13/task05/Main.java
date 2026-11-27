package week13.task05;

public class Main {
    public static void main(String[] args) {
        BaristaFacade barista = new BaristaFacade(new EspressoPullStrategy());
        barista.prepareBeverage("Ethiopian Yirgacheffe");

        System.out.println();
        barista.setStrategy(new PourOverStrategy());
        barista.prepareBeverage("Colombian Supremo");

        System.out.println();
        barista.setStrategy(new FrenchPressStrategy());
        barista.prepareBeverage("Sumatra Mandheling");
    }
}

