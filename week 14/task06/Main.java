package week14.task06;

public class Main {
    public static void main(String[] args) {
        // Retry wraps Metrics wraps Auth wraps Core so every retry is timed & authed
        HttpClient client = new RetryBackoffDecorator(
            new RequestMetricsDecorator(
                new BearerAuthDecorator(new CoreHttpClient(), "tok_99")
            ), 2
        );
        System.out.println("Result: " + client.execute("GET /orders"));
    }
}

