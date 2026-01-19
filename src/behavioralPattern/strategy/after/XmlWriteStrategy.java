import java.util.List;

public class XmlWriteStrategy implements WriteStrategy {
    @Override
    public String transform(List<SensorData> data) {
        String transformedData = "<sensors>";
        for (SensorData sensor : data) {
            transformedData += "<sensor>" +
                             "<id>" + sensor.getId() + "</id>" +
                             "<temp>" + sensor.getTemperature() + "</temp>" +
                             "<timestamp>" + sensor.getTimestamp() + "</timestamp>" +
                             "</sensor>";
        }
        transformedData += "</sensors>";
        return transformedData;
    }
}
