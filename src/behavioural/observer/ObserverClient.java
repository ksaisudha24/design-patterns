package behavioural.observer;

public class ObserverClient {
    public static void main(String[] args) {
        WeatherObservable weatherObservable = new WeatherObservable();
        WeatherObserver weatherObserver = new WeatherObserver(weatherObservable);

        weatherObservable.setWeatherParams(24.0, 1.0);
    }
}
