package structural.decorator;

public class CheeseDominator implements Pizza {
    @Override
    public String getDescription() {
        return "Cheese Dominator Pizza";
    }

    @Override
    public double getPrice() {
        return 350.0;
    }
}
