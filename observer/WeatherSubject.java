package observer;

public interface WeatherSubject {
    void registerObserver(WeatherObserver observer);

    void unregisterObserver(WeatherObserver observer);

    void notifyObservers();
}
