package week13.task15;

public interface ClimateStrategy {
    String[] decideStates(double tempC, int humidityPct);
    String mode();
}

class EcoAwayStrategy implements ClimateStrategy {
    @Override
    public String[] decideStates(double tempC, int humidityPct) {
        String comp = tempC > 27.0 ? "LOW" : "OFF";
        return new String[]{comp, "LOW"};
    }

    @Override
    public String mode() { return "EcoAway"; }
}

class ComfortHoldStrategy implements ClimateStrategy {
    @Override
    public String[] decideStates(double tempC, int humidityPct) {
        String comp = tempC > 23.0 ? "MED" : "OFF";
        String fan = humidityPct > 60 ? "MED" : "AUTO";
        return new String[]{comp, fan};
    }

    @Override
    public String mode() { return "ComfortHold"; }
}

class RapidPreconditionStrategy implements ClimateStrategy {
    @Override
    public String[] decideStates(double tempC, int humidityPct) {
        return new String[]{"HIGH", "HIGH"};
    }

    @Override
    public String mode() { return "RapidPrecondition"; }
}

