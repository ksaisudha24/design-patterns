package behavioural.command;

public class SetTempCommand implements ICommand {
    private final AirConditioner ac;
    private final double temperature;
    private double prevTemp;

    public SetTempCommand(double temperature, AirConditioner ac) {
        this.temperature = temperature;
        this.ac = ac;
    }

    @Override
    public void execute() {
        prevTemp = ac.getTemperature();
        ac.setTemperature(temperature);
    }

    @Override
    public void undo() {
        ac.setTemp(prevTemp);
    }
}
