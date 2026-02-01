package behavioural.state;

public class TrafficLight {

    private TrafficLightState trafficLightState;


    public TrafficLight(TrafficLightState trafficLightState) {
        this.trafficLightState = trafficLightState;
    }

    public TrafficLightState getTrafficLightState() {
        return trafficLightState;
    }

    public void setTrafficLightState(TrafficLightState trafficLightState) {
        this.trafficLightState = trafficLightState;
    }

    public void change() {
        trafficLightState.action(this);
    }
}
