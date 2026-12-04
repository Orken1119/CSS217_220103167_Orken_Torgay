package week14.task20;

class StockStatus {
    final String itemId;
    final int qty;

    StockStatus(String itemId, int qty) {
        this.itemId = itemId;
        this.qty = qty;
    }

    @Override
    public String toString() {
        return "StockStatus{item='" + itemId + "', qty=" + qty + "}";
    }
}

public interface InventoryLookup {
    StockStatus checkAvailability(String itemId);
}

class SimulatedSocketTransport {
    private int calls = 0;

    String send(String payload) {
        calls++;
        System.out.println("  [Socket TX] " + payload);
        if (calls == 1) {
            throw new RuntimeException("socket timeout");
        }
        String item = payload.split(":")[1];
        return "OK:" + item + ":14";
    }
}

class RemoteInventoryProxy implements InventoryLookup {
    private final SimulatedSocketTransport transport = new SimulatedSocketTransport();

    @Override
    public StockStatus checkAvailability(String itemId) {
        String req = "CHECK:" + itemId;
        String resp = null;
        for (int attempt = 1; attempt <= 2; attempt++) {
            try {
                resp = transport.send(req);
                break;
            } catch (RuntimeException e) {
                System.out.println("  [RPC] retry after error: " + e.getMessage());
                if (attempt == 2) throw e;
            }
        }
        String[] parts = resp.split(":");
        return new StockStatus(parts[1], Integer.parseInt(parts[2]));
    }
}

