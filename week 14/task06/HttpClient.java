package week14.task06;

public interface HttpClient {
    String execute(String request);
}

class CoreHttpClient implements HttpClient {
    private int calls = 0;

    @Override
    public String execute(String request) {
        calls++;
        if (calls < 2) {
            throw new RuntimeException("503 transient error");
        }
        return "200 OK (" + request + ")";
    }
}

class BearerAuthDecorator implements HttpClient {
    private final HttpClient inner;
    private final String token;

    BearerAuthDecorator(HttpClient inner, String token) {
        this.inner = inner;
        this.token = token;
    }

    @Override
    public String execute(String request) {
        return inner.execute(request + " [Auth:Bearer " + token + "]");
    }
}

class RequestMetricsDecorator implements HttpClient {
    private final HttpClient inner;

    RequestMetricsDecorator(HttpClient inner) { this.inner = inner; }

    @Override
    public String execute(String request) {
        long t0 = System.nanoTime();
        try {
            return inner.execute(request);
        } finally {
            long us = (System.nanoTime() - t0) / 1000;
            System.out.println("  [Metrics] attempt took " + us + "us");
        }
    }
}

class RetryBackoffDecorator implements HttpClient {
    private final HttpClient inner;
    private final int maxRetries;

    RetryBackoffDecorator(HttpClient inner, int maxRetries) {
        this.inner = inner;
        this.maxRetries = maxRetries;
    }

    @Override
    public String execute(String request) {
        RuntimeException lastErr = null;
        for (int attempt = 0; attempt <= maxRetries; attempt++) {
            try {
                return inner.execute(request);
            } catch (RuntimeException e) {
                lastErr = e;
                System.out.println("  [Retry] attempt " + (attempt+1) + " failed: " + e.getMessage());
            }
        }
        throw lastErr;
    }
}

