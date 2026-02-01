package structural.bridge;

public class Fish extends LivingOrganism {

    public Fish(BreathingMechanism breathingMechanism) {
        super(breathingMechanism);
    }

    @Override
    public void display() {
        System.out.println("Displaying fish:");
        breathingMechanism.breathe();
    }
}
