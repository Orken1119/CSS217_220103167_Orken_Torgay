package week13.task08;

class InventoryLockService {
    boolean lock(String item, int qty) {
        System.out.println("  [Inventory] locked " + qty + "x " + item);
        return true;
    }

    void release(String item, int qty) {
        System.out.println("  [Inventory] released lock for " + qty + "x " + item);
    }
}

class TaxEngine {
    double addTax(double subtotal) {
        return Math.round(subtotal * 1.12 * 100.0) / 100.0;
    }
}

class PaymentProcessor {
    boolean charge(PaymentStrategy strat, double total) {
        return strat.authorize(total);
    }
}

class ReceiptGenerator {
    void print(String item, double total, String method) {
        System.out.println("  [Receipt] " + item + " | paid $" + total + " via " + method);
    }
}

