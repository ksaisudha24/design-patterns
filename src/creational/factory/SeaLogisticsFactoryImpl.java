package creational.factory;

public class SeaLogisticsFactoryImpl extends LogisticsFactory {
    @Override
    public Vehicle createVehicle() {
        return new Ship();
    }
}
