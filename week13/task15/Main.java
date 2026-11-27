package week13.task15;

public class Main {
    public static void main(String[] args) {
        HvacControlFacade hvac = new HvacControlFacade(new EcoAwayStrategy());
        hvac.regulateZone("office-1");

        hvac.setStrategy(new ComfortHoldStrategy());
        hvac.regulateZone("office-1");

        hvac.setStrategy(new RapidPreconditionStrategy());
        hvac.regulateZone("server-room");
    }
}

