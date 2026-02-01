package behavioural.observer;

public class WeatherObserver {
    private final WeatherObservable weatherObservable;

    public WeatherObserver(WeatherObservable weatherObservable) {
        this.weatherObservable = weatherObservable;
        weatherObservable.addObserver(this);
    }

    public void notifyObserver() {
        System.out.println("Update in weather");
        display();
    }

    public void display() {
        System.out.println(weatherObservable.toString());
    }
}
