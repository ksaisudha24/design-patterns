package creational.factory;

public class Ship implements Vehicle {
    @Override
    public void transport() {
        System.out.println("Transporting via Ship");
    }
}
