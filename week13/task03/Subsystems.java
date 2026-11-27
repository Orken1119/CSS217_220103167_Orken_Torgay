package week13.task03;

class Order {
    final String id;
    final double weightKg;
    final int distanceKm;
    final String city;

    Order(String id, double weightKg, int distanceKm, String city) {
        this.id = id;
        this.weightKg = weightKg;
        this.distanceKm = distanceKm;
        this.city = city;
    }
}

class BoxSelector {
    String pickBox(double weightKg) {
        if (weightKg <= 1.0) return "Small Mailer";
        if (weightKg <= 5.0) return "Medium Box";
        return "Heavy Crate";
    }
}

class RateCalculator {
    double compute(ShippingRateStrategy strat, double weight, int dist) {
        return Math.round(strat.calculate(weight, dist) * 100.0) / 100.0;
    }
}

class LabelPrinter {
    void print(String orderId, String box, String service, double cost, String city) {
        System.out.println("[Label] #" + orderId + " | " + box + " | " + service + " -> " + city + " ($" + cost + ")");
    }
}

