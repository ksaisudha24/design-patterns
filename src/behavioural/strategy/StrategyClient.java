package behavioural.strategy;

public class StrategyClient {
    public static void main(String[] args) {
        DiscountStrategy percentageDiscountStrategy = new PercentageDiscountStrategy();
        DiscountStrategy fixedDiscountStrategy = new FixedDiscountStrategy();

        DiscountProvider discountProvider = new DiscountProvider();
        discountProvider.setDiscountStrategy(percentageDiscountStrategy);
        discountProvider.calcDiscount(3000.0);

        discountProvider.setDiscountStrategy(fixedDiscountStrategy);
        discountProvider.calcDiscount(3000.0);
    }
}
