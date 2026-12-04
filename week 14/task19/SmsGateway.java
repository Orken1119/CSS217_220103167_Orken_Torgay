package week14.task19;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public interface SmsGateway {
    void sendMessage(String recipient, String text);
}

class CarrierSmsGateway implements SmsGateway {
    @Override
    public void sendMessage(String recipient, String text) {
        System.out.println("  [Carrier] SMS -> " + recipient + ": " + text);
    }
}

class RateLimitProxy implements SmsGateway {
    private final SmsGateway real;
    private final String clientKey;
    private final int maxPerWindow;
    private final long windowMs;
    private final Map<String, Deque<Long>> buckets = new HashMap<>();

    RateLimitProxy(SmsGateway real, String clientKey, int maxPerWindow, long windowMs) {
        this.real = real;
        this.clientKey = clientKey;
        this.maxPerWindow = maxPerWindow;
        this.windowMs = windowMs;
    }

    @Override
    public void sendMessage(String recipient, String text) {
        long now = System.currentTimeMillis();
        Deque<Long> q = buckets.computeIfAbsent(clientKey, k -> new ArrayDeque<>());
        while (!q.isEmpty() && now - q.peekFirst() > windowMs) {
            q.pollFirst();
        }
        if (q.size() >= maxPerWindow) {
            throw new IllegalStateException("rate limit exceeded for " + clientKey);
        }
        q.addLast(now);
        real.sendMessage(recipient, text);
    }
}

