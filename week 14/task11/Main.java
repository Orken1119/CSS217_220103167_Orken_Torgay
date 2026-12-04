package week14.task11;

public class Main {
    public static void main(String[] args) {
        JsonAnalyticsConsumer consumer = json -> System.out.println("[Analytics] " + json);
        XmlStockTicker ticker = new XmlStockTicker();
        XmlFeedAdapter adapter = new XmlFeedAdapter(consumer);

        adapter.forwardXml(ticker.nextTickXml());
        adapter.forwardXml(ticker.nextTickNoMeta());
    }
}

