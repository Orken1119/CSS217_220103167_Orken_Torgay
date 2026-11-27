package week13.task19;

class GpsBarometerUnit {
    void updateAlt(int meters) { System.out.println("  [GPS/Baro] alt=" + meters + "m"); }
}

class BatteryHealthMonitor {
    double voltage(boolean lowTest) { return lowTest ? 10.2 : 22.8; }
}

class PayloadLatchController {
    boolean verifyLocked() { return true; }
}

class RotorEscDriver {
    void fly(String cmd) { System.out.println("  [RotorESC] " + cmd); }
    void emergencyLand() { System.out.println("  [RotorESC] EMERGENCY LANDING INITIATED"); }
}

