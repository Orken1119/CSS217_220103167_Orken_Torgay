package week13.task01;

public interface LightingStrategy {
    int[] computeSettings(int ambientLux, boolean occupied);
    String name();
}

class EcoDimStrategy implements LightingStrategy {
    @Override
    public int[] computeSettings(int ambientLux, boolean occupied) {
        if (!occupied) return new int[]{0, 2700};
        int brightness = Math.max(20, 70 - ambientLux / 10);
        return new int[]{brightness, 3000};
    }

    @Override
    public String name() { return "EcoDim"; }
}

class ReadingFocusStrategy implements LightingStrategy {
    @Override
    public int[] computeSettings(int ambientLux, boolean occupied) {
        if (!occupied) return new int[]{10, 4000};
        int brightness = ambientLux < 300 ? 95 : 80;
        return new int[]{brightness, 5000};
    }

    @Override
    public String name() { return "ReadingFocus"; }
}

class AmbientPartyStrategy implements LightingStrategy {
    @Override
    public int[] computeSettings(int ambientLux, boolean occupied) {
        return new int[]{occupied ? 65 : 35, 2200};
    }

    @Override
    public String name() { return "AmbientParty"; }
}
