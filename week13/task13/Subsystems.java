package week13.task13;

import java.util.LinkedHashMap;
import java.util.Map;

class QuerySanitizer {
    String clean(String sql) {
        return sql.trim().replaceAll("\\s+", " ");
    }
}

class MemoryCacheStore {
    private final Map<String, String> map = new LinkedHashMap<>(16, 0.75f, true);
    private final int maxCap = 2;

    String get(String key) { return map.get(key); }

    void put(String key, String val, CachePolicyStrategy policy) {
        if (map.size() >= maxCap && !map.containsKey(key)) {
            String victim = policy.evictCandidate(map);
            if (victim != null) {
                map.remove(victim);
                System.out.println("  [Cache:" + policy.name() + "] evicted " + victim);
            }
        }
        map.put(key, val);
    }
}

class ConnectionPool {
    String runDb(String sql, String params) {
        System.out.println("  [DB] executing: " + sql + " [" + params + "]");
        return "rows(" + params + ")";
    }
}

class QueryMetricsRecorder {
    void record(boolean hit) {
        System.out.println("  [Metrics] " + (hit ? "CACHE_HIT" : "CACHE_MISS"));
    }
}

