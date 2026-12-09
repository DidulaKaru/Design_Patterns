package observer;

@FunctionalInterface
public interface WeatherObserver {
    void onMeasurement(WeatherSnapshot snapshot);
}
