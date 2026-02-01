package structural.bridge;

public abstract class LivingOrganism {

    public final BreathingMechanism breathingMechanism;

    public LivingOrganism(BreathingMechanism breathingMechanism) {
        this.breathingMechanism = breathingMechanism;
    }

    abstract void display();
}
