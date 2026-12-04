package week14.task11;

public interface JsonAnalyticsConsumer {
    void ingestJson(String jsonPayload);
}

class XmlStockTicker {
    String nextTickXml() {
        return "<tick symbol=\"AAPL\" price=\"229.40\"><meta exchange=\"NASDAQ\"/></tick>";
    }

    String nextTickNoMeta() {
        return "<tick symbol=\"MSFT\" price=\"418.10\"></tick>";
    }
}

class XmlFeedAdapter {
    private final JsonAnalyticsConsumer consumer;

    XmlFeedAdapter(JsonAnalyticsConsumer consumer) {
        this.consumer = consumer;
    }

    void forwardXml(String xml) {
        String sym = extractAttr(xml, "symbol", "UNKNOWN");
        String price = extractAttr(xml, "price", "0.00");
        String exch = extractAttr(xml, "exchange", "N/A");
        String json = String.format("{\"symbol\":\"%s\",\"price\":%s,\"exchange\":\"%s\"}", sym, price, exch);
        consumer.ingestJson(json);
    }

    private String extractAttr(String xml, String attr, String fallback) {
        String key = attr + "=\"";
        int idx = xml.indexOf(key);
        if (idx < 0) return fallback;
        int start = idx + key.length();
        int end = xml.indexOf("\"", start);
        return end > start ? xml.substring(start, end) : fallback;
    }
}

