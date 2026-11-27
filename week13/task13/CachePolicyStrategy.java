package week13.task13;

import java.util.LinkedHashMap;
import java.util.Map;

public interface CachePolicyStrategy {
    String evictCandidate(Map<String, String> cache);
    String name();
}

class LruEvictionStrategy implements CachePolicyStrategy {
    @Override
    public String evictCandidate(Map<String, String> cache) {
        return cache.isEmpty() ? null : cache.keySet().iterator().next();
    }

    @Override
    public String name() { return "LRU"; }
}

class FifoEvictionStrategy implements CachePolicyStrategy {
    @Override
    public String evictCandidate(Map<String, String> cache) {
        return cache.isEmpty() ? null : cache.keySet().iterator().next();
    }

    @Override
    public String name() { return "FIFO"; }
}

class TtlExpirationStrategy implements CachePolicyStrategy {
    @Override
    public String evictCandidate(Map<String, String> cache) {
        return cache.isEmpty() ? null : cache.keySet().iterator().next();
    }

    @Override
    public String name() { return "TTL"; }
}

