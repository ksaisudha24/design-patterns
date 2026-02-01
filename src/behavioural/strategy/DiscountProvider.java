package behavioural.strategy;

public class DiscountProvider {
    private DiscountStrategy discountStrategy;

    public DiscountProvider() {
    }

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public void calcDiscount(double price) {
        System.out.println("Actual price: "  + price);
        System.out.println("Price after discount: " + discountStrategy.provideDiscount(price));
    }
}
