package behavioural.state;

public class StateClient {
    public static void main(String[] args) {
        TrafficLight trafficLight = new TrafficLight(new RedState());
        trafficLight.change();
        trafficLight.change();
        trafficLight.change();
        trafficLight.change();
        System.out.println(trafficLight.getTrafficLightState());
    }
}
