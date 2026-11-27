package week13.task15;

public class HvacControlFacade {
    private final ThermostatSensor thermo = new ThermostatSensor();
    private final HumidityMonitor humid = new HumidityMonitor();
    private final DamperActuator damper = new DamperActuator();
    private final CompressorRelay compressor = new CompressorRelay();
    private ClimateStrategy strategy;

    public HvacControlFacade(ClimateStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(ClimateStrategy strategy) {
        this.strategy = strategy;
    }

    public void regulateZone(String zoneId) {
        double t = thermo.readTemp(zoneId);
        int h = humid.readHumidity(zoneId);
        String[] st = strategy.decideStates(t, h);
        System.out.println("Zone " + zoneId + " (" + t + "C, " + h + "%) -> " + strategy.mode());
        compressor.setCompressor(zoneId, st[0]);
        damper.setFan(zoneId, st[1]);
    }
}

