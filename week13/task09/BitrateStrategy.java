package week13.task09;

public interface BitrateStrategy {
    String targetResolution(double mbps);
}

class DataSaverStrategy implements BitrateStrategy {
    @Override
    public String targetResolution(double mbps) {
        return mbps < 1.5 ? "360p" : "480p";
    }
}

class BalancedAutoStrategy implements BitrateStrategy {
    @Override
    public String targetResolution(double mbps) {
        if (mbps < 3.0) return "480p";
        if (mbps < 8.0) return "720p";
        return "1080p";
    }
}

class UltraHdStrategy implements BitrateStrategy {
    @Override
    public String targetResolution(double mbps) {
        return mbps >= 18.0 ? "4K" : "1080p";
    }
}

