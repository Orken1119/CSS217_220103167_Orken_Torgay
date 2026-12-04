package week14.task07;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Double> items = List.of(40.0, 35.0, 25.0);

        // Discounts first -> shipping check against post-discount subtotal -> tax
        CartCalculator calc = new RegionalTaxDecorator(
            new FreeShippingThresholdDecorator(
                new FlatVoucherDecorator(
                    new PercentageCouponDecorator(new BaseCartCalculator(), 0.10),
                    15.0
                ),
                80.0, 9.99
            ),
            0.12
        );

        System.out.printf("Final total: $%.2f%n", calc.calculateTotal(items));
    }
}

