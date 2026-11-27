package week13.task20;

public class Main {
    public static void main(String[] args) {
        PortfolioFacade pf = new PortfolioFacade(new BalancedIndexStrategy());
        pf.rebalanceAccount("acct-77");

        pf.setStrategy(new CapitalPreservationStrategy());
        pf.rebalanceAccount("acct-77");
    }
}

