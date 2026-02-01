package behavioural.command;

public class TurnOffCommand implements ICommand {
    private final AirConditioner ac;
    private boolean prevState;

    public TurnOffCommand(AirConditioner ac) {
        this.ac = ac;
    }

    @Override
    public void execute() {
        prevState = ac.isOn();
        ac.turnOff();
    }

    @Override
    public void undo() {
        prevState = ac.isOn();
        if (prevState) {
            ac.turnOff();
        }
    }

}
