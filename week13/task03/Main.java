package week13.task03;

public class Main {
    public static void main(String[] args) {
        Order o1 = new Order("ORD-401", 2.4, 120, "Astana");
        Order o2 = new Order("ORD-402", 0.6, 15, "Almaty");

        ShippingFacade shipping = new ShippingFacade(new StandardGroundStrategy());
        shipping.dispatchOrder(o1);

        shipping.setStrategy(new ExpressAirStrategy());
        shipping.dispatchOrder(o1);

        shipping.setStrategy(new SameDayCourierStrategy());
        shipping.dispatchOrder(o2);
    }
}

