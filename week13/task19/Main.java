package week13.task19;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        FlightControlFacade drone = new FlightControlFacade(new EnergyOptimalFlight());
        drone.executeDeliveryLeg(List.of("Hub", "PointA", "DropZone"));

        drone.setStrategy(new WindCompensationFlight());
        drone.setSimulateCriticalBattery(true);
        drone.executeDeliveryLeg(List.of("DropZone", "Hub"));
    }
}

