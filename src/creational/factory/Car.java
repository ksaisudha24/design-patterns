package creational.factory;

public class Car implements Vehicle {
    @Override
    public void transport() {
        System.out.println("Transporting via Car");
    }
}
