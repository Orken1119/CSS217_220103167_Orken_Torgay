package week13.task05;

public class BaristaFacade {
    private final BeanGrinder grinder = new BeanGrinder();
    private final WaterBoiler boiler = new WaterBoiler();
    private final BrewChamber chamber = new BrewChamber();
    private BrewingStrategy strategy;

    public BaristaFacade(BrewingStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(BrewingStrategy strategy) {
        this.strategy = strategy;
    }

    public void prepareBeverage(String beanType) {
        if (beanType == null || beanType.isBlank()) throw new IllegalArgumentException("beanType required");
        System.out.println("Preparing " + strategy.style() + " with " + beanType);
        grinder.grind(beanType, strategy.style());
        boiler.heatTo(strategy.waterTempC());
        chamber.brew(strategy.extractionSec(), strategy.style());
    }
}

