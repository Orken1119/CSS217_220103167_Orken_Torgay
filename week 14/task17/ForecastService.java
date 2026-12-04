package week14.task17;

import java.util.HashMap;
import java.util.Map;

public interface ForecastService {
    String getForecast(String cityCode);
}

class RemoteWeatherApi implements ForecastService {
    @Override
    public String getForecast(String cityCode) {
        System.out.println("  [RemoteAPI] fetching live forecast for " + cityCode);
        return cityCode + ": -4C Clear";
    }
}

class CachingForecastProxy implements ForecastService {
    private final ForecastService api;
    private final long ttlMs;
    private final Map<String, Entry> cache = new HashMap<>();

    private static class Entry {
        final String data;
        final long expiresAt;
        Entry(String data, long expiresAt) {
            this.data = data;
            this.expiresAt = expiresAt;
        }
    }

    CachingForecastProxy(ForecastService api, long ttlMs) {
        this.api = api;
        this.ttlMs = ttlMs;
    }

    @Override
    public String getForecast(String cityCode) {
        long now = System.currentTimeMillis();
        Entry e = cache.get(cityCode);
        if (e != null && now < e.expiresAt) {
            System.out.println("  [Cache] hit for " + cityCode);
            return e.data;
        }
        String fresh = api.getForecast(cityCode);
        cache.put(cityCode, new Entry(fresh, now + ttlMs));
        return fresh;
    }
}

