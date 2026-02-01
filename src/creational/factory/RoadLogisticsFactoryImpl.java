package creational.factory;

public class RoadLogisticsFactoryImpl extends LogisticsFactory{
    @Override
    public Vehicle createVehicle() {
        return new Car();
    }
}
