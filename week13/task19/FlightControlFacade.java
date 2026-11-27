package week13.task19;

import java.util.List;

public class FlightControlFacade {
    private final GpsBarometerUnit gps = new GpsBarometerUnit();
    private final BatteryHealthMonitor battery = new BatteryHealthMonitor();
    private final PayloadLatchController latch = new PayloadLatchController();
    private final RotorEscDriver rotors = new RotorEscDriver();
    private FlightPathStrategy strategy;
    private boolean simulateCriticalBattery = false;

    public FlightControlFacade(FlightPathStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(FlightPathStrategy strategy) {
        this.strategy = strategy;
    }

    public void setSimulateCriticalBattery(boolean flag) {
        this.simulateCriticalBattery = flag;
    }

    public void executeDeliveryLeg(List<String> waypoints) {
        if (!latch.verifyLocked()) throw new IllegalStateException("payload latch unlocked");
        if (waypoints == null || waypoints.size() < 2) throw new IllegalArgumentException("need >=2 waypoints");

        gps.updateAlt(45);
        for (int i = 0; i < waypoints.size() - 1; i++) {
            if (battery.voltage(simulateCriticalBattery) < 11.0) {
                rotors.emergencyLand();
                return;
            }
            rotors.fly(strategy.planLeg(waypoints.get(i), waypoints.get(i+1)));
        }
    }
}

