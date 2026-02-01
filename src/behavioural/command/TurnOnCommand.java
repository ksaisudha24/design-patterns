package behavioural.command;

public class TurnOnCommand implements ICommand {
    private final AirConditioner ac;
    private boolean prevState;

    public TurnOnCommand(AirConditioner ac) {
        this.ac = ac;
    }

    @Override
    public void execute() {
        prevState = ac.isOn();
        ac.turnOn();
    }

    @Override
    public void undo() {
        prevState = ac.isOn();
        if (!prevState) {
            ac.turnOff();
        }
    }
}
