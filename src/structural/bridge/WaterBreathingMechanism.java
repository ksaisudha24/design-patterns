package structural.bridge;

public class WaterBreathingMechanism implements BreathingMechanism {
    @Override
    public void breathe() {
        System.out.println("Breathing in O2, Breathing out CO2, via gills");
    }
}
