package week13.task10;

public class NavigationFacade {
    private final GpsTracker gps = new GpsTracker();
    private final MapTileLoader tiles = new MapTileLoader();
    private final TrafficFeedClient traffic = new TrafficFeedClient();
    private final VoiceGuidanceUnit voice = new VoiceGuidanceUnit();
    private RoutingStrategy strategy;
    private String dest;

    public NavigationFacade(RoutingStrategy strategy) {
        this.strategy = strategy;
    }

    public void startNavigation(String origin, String destination) {
        this.dest = destination;
        int level = traffic.congestionScore();
        String route = strategy.buildRoute(origin, destination, level);
        tiles.loadArea(route);
        voice.announce(route);
    }

    public void swapStrategy(RoutingStrategy newStrategy, String currentPos) {
        this.strategy = newStrategy;
        if (dest == null) return;
        String pos = gps.currentLocation(currentPos);
        int level = traffic.congestionScore();
        String route = strategy.buildRoute(pos, dest, level);
        tiles.loadArea(route);
        voice.announce("Recalculated: " + route);
    }
}

