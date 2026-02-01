package structural.decorator;

public class DecoratorClient {
    public static void main(String[] args) {
        Pizza pizza = new ExtraCheeseDecorator(new MushroomDecorator(new PlainPizza()));
        System.out.println(pizza.getDescription());
        System.out.println(pizza.getPrice());
    }
}
