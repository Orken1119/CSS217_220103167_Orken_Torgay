package week13.task03;

public class ShippingFacade {
    private final BoxSelector boxes = new BoxSelector();
    private final RateCalculator calc = new RateCalculator();
    private final LabelPrinter printer = new LabelPrinter();
    private ShippingRateStrategy strategy;

    public ShippingFacade(ShippingRateStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(ShippingRateStrategy strategy) {
        this.strategy = strategy;
    }

    public void dispatchOrder(Order order) {
        if (order == null || order.weightKg <= 0) {
            throw new IllegalArgumentException("invalid order");
        }
        String box = boxes.pickBox(order.weightKg);
        double price = calc.compute(strategy, order.weightKg, order.distanceKm);
        printer.print(order.id, box, strategy.serviceName(), price, order.city);
    }
}

