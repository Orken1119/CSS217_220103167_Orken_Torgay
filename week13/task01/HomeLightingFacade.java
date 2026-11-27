package week13.task01;

public class HomeLightingFacade {
    private final PowerGridMonitor grid = new PowerGridMonitor();
    private final DimmerHardware dimmer = new DimmerHardware();
    private final RoomSensor sensor = new RoomSensor();
    private LightingStrategy strategy;

    public HomeLightingFacade(LightingStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(LightingStrategy strategy) {
        if (strategy == null) throw new IllegalArgumentException("strategy cannot be null");
        this.strategy = strategy;
    }

    public void applyScene(String roomId) {
        if (roomId == null || roomId.isBlank()) {
            throw new IllegalArgumentException("roomId is empty");
        }
        int lux = sensor.readAmbientLux(roomId);
        boolean occupied = sensor.isOccupied(roomId);
        int[] cfg = strategy.computeSettings(lux, occupied);

        int watts = grid.estimateWatts(cfg[0]);
        if (!grid.hasCapacity(watts)) {
            System.out.println("[Grid] over capacity for " + roomId + ", capping brightness");
            cfg[0] = 50;
        }
        System.out.println("Applying " + strategy.name() + " to " + roomId);
        dimmer.setLevel(roomId, cfg[0], cfg[1]);
    }
}
