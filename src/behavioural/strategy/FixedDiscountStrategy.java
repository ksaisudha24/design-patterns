package behavioural.strategy;

public class FixedDiscountStrategy implements DiscountStrategy {
    @Override
    public double provideDiscount(double price) {
        return price - 20.0;
    }
}
