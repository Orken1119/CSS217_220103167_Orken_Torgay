package week13.task16;

public class Main {
    public static void main(String[] args) {
        UnderwritingFacade uw = new UnderwritingFacade(new ConservativeCreditStrategy());
        System.out.println(uw.assess("app-fraud-9", 500, 4000));
        System.out.println(uw.assess("app-vip", 1200, 5000));

        uw.setStrategy(new CashFlowGrowthStrategy());
        System.out.println(uw.assess("app-102", 2000, 8000));
    }
}

