package week14.task17;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ForecastService svc = new CachingForecastProxy(new RemoteWeatherApi(), 80);
        System.out.println(svc.getForecast("ALA"));
        System.out.println(svc.getForecast("ALA"));

        Thread.sleep(100);
        System.out.println(svc.getForecast("ALA"));
    }
}

