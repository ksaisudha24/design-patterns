package behavioural.strategy;

public class PercentageDiscountStrategy implements DiscountStrategy {
    @Override
    public double provideDiscount(double price) {
        return price - (0.01 * price);
    }
}
