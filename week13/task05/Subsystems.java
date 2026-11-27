package week13.task05;

class BeanGrinder {
    void grind(String beanType, String style) {
        String size = style.equals("Espresso") ? "fine" : (style.equals("French Press") ? "coarse" : "medium");
        System.out.println("  [Grinder] grinding " + beanType + " (" + size + ")");
    }
}

class WaterBoiler {
    void heatTo(int tempC) {
        System.out.println("  [Boiler] heating water to " + tempC + "C");
    }
}

class BrewChamber {
    void brew(int sec, String style) {
        System.out.println("  [Chamber] extracting " + style + " for " + sec + "s");
    }
}

