package behavioural.observer;

import java.util.ArrayList;
import java.util.List;

public class WeatherObservable {
    List<WeatherObserver> weatherObservers = new ArrayList<>();
    private double temp;
    private double humidity;

    public void addObserver(WeatherObserver weatherObserver) {
        weatherObservers.add(weatherObserver);
    }

    public void removeObserver(WeatherObserver weatherObserver) {
        weatherObservers.remove(weatherObserver);
    }

    public void update() {
        for (WeatherObserver weatherObserver: weatherObservers) {
            weatherObserver.notifyObserver();
        }
    }

    public void setWeatherParams(double temp, double humidity) {
        this.temp = temp;
        this.humidity = humidity;
        update();
    }

    public double getTemp() {
        return temp;
    }

    public double getHumidity() {
        return humidity;
    }

    @Override
    public String toString() {
        return "WeatherObservable{" +
                "temp=" + temp +
                ", weatherObservers=" + weatherObservers +
                ", humidity=" + humidity +
                '}';
    }


}
