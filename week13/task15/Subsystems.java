package week13.task15;

class ThermostatSensor {
    double readTemp(String zoneId) {
        return zoneId.equals("server-room") ? 28.5 : 24.2;
    }
}

class HumidityMonitor {
    int readHumidity(String zoneId) {
        return zoneId.equals("server-room") ? 45 : 64;
    }
}

class DamperActuator {
    void setFan(String zoneId, String fanState) {
        System.out.println("  [Damper] " + zoneId + " fan=" + fanState);
    }
}

class CompressorRelay {
    void setCompressor(String zoneId, String compState) {
        System.out.println("  [Compressor] " + zoneId + " level=" + compState);
    }
}

