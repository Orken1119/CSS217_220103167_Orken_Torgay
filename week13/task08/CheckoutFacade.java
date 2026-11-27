package week13.task08;

public class CheckoutFacade {
    private final InventoryLockService inventory = new InventoryLockService();
    private final TaxEngine tax = new TaxEngine();
    private final PaymentProcessor processor = new PaymentProcessor();
    private final ReceiptGenerator receipts = new ReceiptGenerator();
    private PaymentStrategy strategy;

    public CheckoutFacade(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean checkout(String item, int qty, double subtotal) {
        if (!inventory.lock(item, qty)) return false;
        double total = tax.addTax(subtotal);
        boolean ok = processor.charge(strategy, total);
        if (!ok) {
            System.out.println("  [Checkout] payment declined, rolling back inventory");
            inventory.release(item, qty);
            return false;
        }
        receipts.print(item, total, strategy.method());
        return true;
    }
}

