package week13.task05;

public interface BrewingStrategy {
    int waterTempC();
    int extractionSec();
    String style();
}

class EspressoPullStrategy implements BrewingStrategy {
    @Override public int waterTempC() { return 93; }
    @Override public int extractionSec() { return 28; }
    @Override public String style() { return "Espresso"; }
}

class PourOverStrategy implements BrewingStrategy {
    @Override public int waterTempC() { return 96; }
    @Override public int extractionSec() { return 165; }
    @Override public String style() { return "Pour-Over"; }
}

class FrenchPressStrategy implements BrewingStrategy {
    @Override public int waterTempC() { return 94; }
    @Override public int extractionSec() { return 240; }
    @Override public String style() { return "French Press"; }
}

