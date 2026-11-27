package week13.task19;

public interface FlightPathStrategy {
    String planLeg(String from, String to);
}

class EnergyOptimalFlight implements FlightPathStrategy {
    @Override
    public String planLeg(String from, String to) {
        return "cruise-glide " + from + " -> " + to;
    }
}

class WindCompensationFlight implements FlightPathStrategy {
    @Override
    public String planLeg(String from, String to) {
        return "wind-vector-adjusted " + from + " -> " + to;
    }
}

class HighObstacleClearanceFlight implements FlightPathStrategy {
    @Override
    public String planLeg(String from, String to) {
        return "high-alt(+60m) " + from + " -> " + to;
    }
}

