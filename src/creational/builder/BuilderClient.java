package creational.builder;

public class BuilderClient {
    public static void main(String[] args) {
        Pizza pizza = new Pizza.Builder("Thin crust")
                .cheese("Mozzarella")
                .toppings("Corn").build();
        System.out.println(pizza.toString());
    }
}
