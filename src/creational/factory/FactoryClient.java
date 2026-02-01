package creational.factory;

public class FactoryClient {
    public static void main(String[] args) {
        LogisticsFactory roadLogistics = new RoadLogisticsFactoryImpl();
        roadLogistics.planDelivery();

        LogisticsFactory seaLogistics = new SeaLogisticsFactoryImpl();
        seaLogistics.planDelivery();
    }
}
