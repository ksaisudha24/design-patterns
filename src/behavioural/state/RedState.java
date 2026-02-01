package behavioural.state;

public class RedState implements TrafficLightState {

    @Override
    public void action(TrafficLight trafficLight) {
        trafficLight.setTrafficLightState(new YellowState());
    }
}
