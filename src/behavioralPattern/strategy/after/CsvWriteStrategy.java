import java.util.List;

public class CsvWriteStrategy implements WriteStrategy {
    @Override
    public String transform(List<SensorData> data) {
        String transformedData = "id,temperature,timestamp\n";
        for (SensorData sensor : data) {
            transformedData += sensor.getId() + "," +
                             sensor.getTemperature() + "," +
                             sensor.getTimestamp() + "\n";
        }
        return transformedData;
    }
}
