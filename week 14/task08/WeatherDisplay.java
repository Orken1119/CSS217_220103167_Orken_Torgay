package week14.task08;

public interface WeatherDisplay {
    double getTempCelsius();
    double getWindKmh();
}

class FahrenheitWeatherStation {
    double readTempF() { return 77.0; }
    double readWindMph() { return 12.5; }
}

class LegacySensorAdapter implements WeatherDisplay {
    private final FahrenheitWeatherStation station;

    LegacySensorAdapter(FahrenheitWeatherStation station) {
        this.station = station;
    }

    @Override
    public double getTempCelsius() {
        return (station.readTempF() - 32.0) * 5.0 / 9.0;
    }

    @Override
    public double getWindKmh() {
        return station.readWindMph() * 1.60934;
    }
}

