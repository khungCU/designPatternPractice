import java.util.List;

class SensorData {
    private String id;
    private double temperature;
    private String timestamp;

    public SensorData(String id, double temperature, String timestamp) {
        this.id = id;
        this.temperature = temperature;
        this.timestamp = timestamp;
    }

    public String getId() { return id; }
    public double getTemperature() { return temperature; }
    public String getTimestamp() { return timestamp; }
}

class DataPipeline {
    private WriteStrategy writeStrategy;
    private DestinationStrategy destinationStrategy;

    public DataPipeline(WriteStrategy writeStrategy, DestinationStrategy destinationStrategy) {
        this.writeStrategy = writeStrategy;
        this.destinationStrategy = destinationStrategy;
    }

    public void processAndWrite(List<SensorData> data) {
        String transformedData = writeStrategy.transform(data);
        destinationStrategy.write(transformedData);
    }
}

public class Main {
    public static void main(String[] args) {
        List<SensorData> data = List.of(
            new SensorData("sensor-1", 23.5, "2024-01-18T10:00:00"),
            new SensorData("sensor-2", 24.1, "2024-01-18T10:00:01")
        );

        // JSON to S3
        DataPipeline pipeline1 = new DataPipeline(new JsonWriteStrategy(), new S3DestinationStrategy());
        pipeline1.processAndWrite(data);

        System.out.println("\n---\n");

        // CSV to Kafka
        DataPipeline pipeline2 = new DataPipeline(new CsvWriteStrategy(), new KafkaDestinationStrategy());
        pipeline2.processAndWrite(data);

        System.out.println("\n---\n");

        // XML to Snowflake
        DataPipeline pipeline3 = new DataPipeline(new XmlWriteStrategy(), new SnowflakeDestinationStrategy());
        pipeline3.processAndWrite(data);
    }
}
