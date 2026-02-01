package structural.bridge;

public class BridgeClient {
    public static void main(String[] args) {
        BreathingMechanism landNasalBreathingMechanism = new LandNasalBreathingMechanism();
        LivingOrganism cow = new Cow(landNasalBreathingMechanism);
        cow.display();

        BreathingMechanism waterBreathingMechanism = new WaterBreathingMechanism();
        LivingOrganism fish = new Fish(waterBreathingMechanism);
        fish.display();
    }
}
