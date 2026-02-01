package creational.factory;

public abstract class LogisticsFactory {
    public abstract Vehicle createVehicle();
    public void planDelivery() {
        Vehicle vehicle = createVehicle();
        System.out.println("Planning Vehicle Delivery");
        vehicle.transport();
    };
}
