package observer;

import java.time.Instant;

public record WeatherSnapshot(
        double temperatureCelsius,
        double relativeHumidity,
        double pressureHpa,
        Instant timestamp) {
}
