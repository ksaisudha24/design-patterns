package behavioural.state;

public class YellowState implements TrafficLightState {
    @Override
    public void action(TrafficLight trafficLight) {
        trafficLight.setTrafficLightState(new GreenState());
    }
}
