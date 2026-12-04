package week14.task07;

import java.util.List;

public interface CartCalculator {
    double calculateTotal(List<Double> items);
}

class BaseCartCalculator implements CartCalculator {
    @Override
    public double calculateTotal(List<Double> items) {
        double sum = 0;
        for (double p : items) sum += p;
        return sum;
    }
}

class PercentageCouponDecorator implements CartCalculator {
    private final CartCalculator inner;
    private final double pct;

    PercentageCouponDecorator(CartCalculator inner, double pct) {
        this.inner = inner;
        this.pct = pct;
    }

    @Override
    public double calculateTotal(List<Double> items) {
        return inner.calculateTotal(items) * (1.0 - pct);
    }
}

class FlatVoucherDecorator implements CartCalculator {
    private final CartCalculator inner;
    private final double amount;

    FlatVoucherDecorator(CartCalculator inner, double amount) {
        this.inner = inner;
        this.amount = amount;
    }

    @Override
    public double calculateTotal(List<Double> items) {
        return Math.max(0.0, inner.calculateTotal(items) - amount);
    }
}

class RegionalTaxDecorator implements CartCalculator {
    private final CartCalculator inner;
    private final double taxRate;

    RegionalTaxDecorator(CartCalculator inner, double taxRate) {
        this.inner = inner;
        this.taxRate = taxRate;
    }

    @Override
    public double calculateTotal(List<Double> items) {
        return inner.calculateTotal(items) * (1.0 + taxRate);
    }
}

class FreeShippingThresholdDecorator implements CartCalculator {
    private final CartCalculator inner;
    private final double threshold;
    private final double shippingFee;

    FreeShippingThresholdDecorator(CartCalculator inner, double threshold, double shippingFee) {
        this.inner = inner;
        this.threshold = threshold;
        this.shippingFee = shippingFee;
    }

    @Override
    public double calculateTotal(List<Double> items) {
        double sub = inner.calculateTotal(items);
        return sub >= threshold ? sub : sub + shippingFee;
    }
}

