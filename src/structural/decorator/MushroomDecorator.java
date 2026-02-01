package structural.decorator;

public class MushroomDecorator extends PizzaDecorator {

    public MushroomDecorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + " + Mushrooms";
    }

    @Override
    public double getPrice() {
        return pizza.getPrice() + 50.0;
    }
}
