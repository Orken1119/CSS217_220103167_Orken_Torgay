package week13.task10;

public interface RoutingStrategy {
    String buildRoute(String origin, String dest, int trafficLevel);
}

class FastestTimeRouting implements RoutingStrategy {
    @Override
    public String buildRoute(String origin, String dest, int trafficLevel) {
        String via = trafficLevel > 7 ? "Bypass Highway" : "Main Ave";
        return origin + " -> " + via + " -> " + dest + " (fastest)";
    }
}

class ShortestDistanceRouting implements RoutingStrategy {
    @Override
    public String buildRoute(String origin, String dest, int trafficLevel) {
        return origin + " -> Direct Streets -> " + dest + " (shortest km)";
    }
}

class AvoidTollsRouting implements RoutingStrategy {
    @Override
    public String buildRoute(String origin, String dest, int trafficLevel) {
        return origin + " -> Free Ring Road -> " + dest + " (no tolls)";
    }
}

