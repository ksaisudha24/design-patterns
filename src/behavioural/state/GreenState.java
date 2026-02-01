package behavioural.state;

public class GreenState implements TrafficLightState {
    @Override
    public void action(TrafficLight trafficLight) {
        trafficLight.setTrafficLightState(new RedState());
    }
}
