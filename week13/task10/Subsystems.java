package week13.task10;

class GpsTracker {
    String currentLocation(String fallback) { return fallback; }
}

class MapTileLoader {
    void loadArea(String route) {
        System.out.println("  [MapTiles] cached tiles for: " + route);
    }
}

class TrafficFeedClient {
    int congestionScore() { return 8; }
}

class VoiceGuidanceUnit {
    void announce(String route) {
        System.out.println("  [Voice] Navigating: " + route);
    }
}

