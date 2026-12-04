package week14.task08;

public class Main {
    public static void main(String[] args) {
        WeatherDisplay display = new LegacySensorAdapter(new FahrenheitWeatherStation());
        System.out.printf("Temp: %.1f C, Wind: %.1f km/h%n", display.getTempCelsius(), display.getWindKmh());
    }
}

