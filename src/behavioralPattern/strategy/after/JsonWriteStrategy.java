import java.util.List;

public class JsonWriteStrategy implements WriteStrategy {
    @Override
    public String transform(List<SensorData> data) {
        String transformedData = "{\"sensors\": [";
        for (int i = 0; i < data.size(); i++) {
            SensorData sensor = data.get(i);
            transformedData += "{\"id\":\"" + sensor.getId() +
                             "\",\"temp\":" + sensor.getTemperature() +
                             ",\"timestamp\":\"" + sensor.getTimestamp() + "\"}";
            if (i < data.size() - 1) transformedData += ",";
        }
        transformedData += "]}";
        return transformedData;
    }
}
