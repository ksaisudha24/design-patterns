package behavioural.command;

public class AirConditioner {
    private boolean isOn;
    private double temperature;

    public boolean isOn() {
        return isOn;
    }

    public void setOn(boolean on) {
        isOn = on;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public void turnOn() {
        this.isOn = true;
    }

    public void turnOff() {
        this.isOn = false;
    }

    public void setTemp(double temp) {
        this.temperature = temp;
    }

    @Override
    public String toString() {
        return "AirConditioner{" +
                "isOn=" + isOn +
                ", temperature=" + temperature +
                '}';
    }

}
