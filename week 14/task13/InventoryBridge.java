package week14.task13;

import java.util.HashMap;
import java.util.Map;

interface ModernInventoryService {
    void updateSku(String sku, int qty);
    int getSkuQty(String sku);
}

interface LegacyErpSystem {
    void writeRecord(String fixedRecord);
    String readRecord(String sku);
}

class TwoWayInventoryAdapter implements ModernInventoryService, LegacyErpSystem {
    private final Map<String, Integer> crmStore = new HashMap<>();
    private final Map<String, String> erpStore = new HashMap<>();
    private boolean syncing = false;

    @Override
    public void updateSku(String sku, int qty) {
        crmStore.put(sku, qty);
        System.out.println("  [CRM] " + sku + " -> " + qty);
        if (!syncing) {
            syncing = true;
            try {
                writeRecord(String.format("%-8s%04d", sku, qty));
            } finally {
                syncing = false;
            }
        }
    }

    @Override
    public int getSkuQty(String sku) {
        return crmStore.getOrDefault(sku, 0);
    }

    @Override
    public void writeRecord(String fixedRecord) {
        String sku = fixedRecord.substring(0, 8).trim();
        int qty = Integer.parseInt(fixedRecord.substring(8).trim());
        erpStore.put(sku, fixedRecord);
        System.out.println("  [ERP] record '" + fixedRecord + "'");
        if (!syncing) {
            syncing = true;
            try {
                updateSku(sku, qty);
            } finally {
                syncing = false;
            }
        }
    }

    @Override
    public String readRecord(String sku) {
        return erpStore.get(sku);
    }
}

