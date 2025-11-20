import java.util.Observable;
import java.util.Observer;

// Observable class (Weather Data)
class WeatherStation extends Observable {
    private float temperature;
    private float humidity;
    private float pressure;

    // Method to set new weather measurements
    public void setMeasurements(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        measurementsChanged();
    }

    // Notify observers when data changes
    public void measurementsChanged() {
        setChanged();
        notifyObservers();
    }

    // Getter methods
    public float getTemperature() { return temperature; }
    public float getHumidity() { return humidity; }
    public float getPressure() { return pressure; }
}

// Observer class (Display Device)
class WeatherDisplay implements Observer {
    private float temperature;
    private float humidity;
    private float pressure;

    @Override
    public void update(Observable o, Object arg) {
        if (o instanceof WeatherStation) {
            WeatherStation ws = (WeatherStation) o;
            this.temperature = ws.getTemperature();
            this.humidity = ws.getHumidity();
            this.pressure = ws.getPressure();
            display();
        }
    }

    public void display() {
        System.out.println("Current Conditions:");
        System.out.println("Temperature: " + temperature + "°C");
        System.out.println("Humidity: " + humidity + "%");
        System.out.println("Pressure: " + pressure + " hPa\n");
    }
}

// Main class to test
public class s3q1 {
    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();
        WeatherDisplay display = new WeatherDisplay();

        // Register observer
        weatherStation.addObserver(display);

        // Set some measurements
        weatherStation.setMeasurements(30.4f, 65.2f, 1013.1f);
        weatherStation.setMeasurements(28.9f, 70.0f, 1010.5f);
        weatherStation.setMeasurements(26.7f, 75.3f, 1009.8f);
    }
}

