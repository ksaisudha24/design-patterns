package structural.bridge;

public class Cow extends LivingOrganism {

    public Cow(BreathingMechanism breathingMechanism) {
        super(breathingMechanism);
    }

    @Override
    public void display() {
        System.out.println("Displaying cow:");
        breathingMechanism.breathe();
    }
}
