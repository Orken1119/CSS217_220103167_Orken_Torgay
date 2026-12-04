package week14.task01;

public interface Beverage {
    String getDescription();
    double getCost();
}

class HouseBlend implements Beverage {
    @Override public String getDescription() { return "House Blend"; }
    @Override public double getCost() { return 2.50; }
}

class DarkRoast implements Beverage {
    @Override public String getDescription() { return "Dark Roast"; }
    @Override public double getCost() { return 2.95; }
}

abstract class CondimentDecorator implements Beverage {
    protected final Beverage inner;

    CondimentDecorator(Beverage inner) {
        this.inner = inner;
    }
}

class SteamedMilk extends CondimentDecorator {
    SteamedMilk(Beverage inner) { super(inner); }
    @Override public String getDescription() { return inner.getDescription() + ", Steamed Milk"; }
    @Override public double getCost() { return inner.getCost() + 0.60; }
}

class CaramelDrizzle extends CondimentDecorator {
    CaramelDrizzle(Beverage inner) { super(inner); }
    @Override public String getDescription() { return inner.getDescription() + ", Caramel Drizzle"; }
    @Override public double getCost() { return inner.getCost() + 0.75; }
}

class WhippedCream extends CondimentDecorator {
    WhippedCream(Beverage inner) { super(inner); }
    @Override public String getDescription() { return inner.getDescription() + ", Whipped Cream"; }
    @Override public double getCost() { return inner.getCost() + 0.50; }
}

