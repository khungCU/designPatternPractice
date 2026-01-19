import java.util.List;

class DataPipeline {
    private String outputFormat;
    private String destinationType;
    
    public DataPipeline(String outputFormat, String destinationType) {
        this.outputFormat = outputFormat;
        this.destinationType = destinationType;
    }
    
    public void processAndWrite(List<SensorData> data) {
        // Transform data based on format
        String transformedData;
        
        if (outputFormat.equals("JSON")) {
            transformedData = "{\"sensors\": [";
            for (int i = 0; i < data.size(); i++) {
                SensorData sensor = data.get(i);
                transformedData += "{\"id\":\"" + sensor.getId() + 
                                 "\",\"temp\":" + sensor.getTemperature() + 
                                 ",\"timestamp\":\"" + sensor.getTimestamp() + "\"}";
                if (i < data.size() - 1) transformedData += ",";
            }
            transformedData += "]}";
            
        } else if (outputFormat.equals("CSV")) {
            transformedData = "id,temperature,timestamp\n";
            for (SensorData sensor : data) {
                transformedData += sensor.getId() + "," + 
                                 sensor.getTemperature() + "," + 
                                 sensor.getTimestamp() + "\n";
            }
            
        } else if (outputFormat.equals("XML")) {
            transformedData = "<sensors>";
            for (SensorData sensor : data) {
                transformedData += "<sensor>" +
                                 "<id>" + sensor.getId() + "</id>" +
                                 "<temp>" + sensor.getTemperature() + "</temp>" +
                                 "<timestamp>" + sensor.getTimestamp() + "</timestamp>" +
                                 "</sensor>";
            }
            transformedData += "</sensors>";
            
        } else {
            throw new IllegalArgumentException("Unknown format: " + outputFormat);
        }
        
        // Write to destination
        if (destinationType.equals("S3")) {
            System.out.println("Writing to S3 bucket...");
            System.out.println("Uploading file: data." + outputFormat.toLowerCase());
            System.out.println("Data: " + transformedData);
            System.out.println("S3 upload complete!");
            
        } else if (destinationType.equals("KAFKA")) {
            System.out.println("Writing to Kafka topic...");
            System.out.println("Topic: sensor-data");
            System.out.println("Data: " + transformedData);
            System.out.println("Kafka message sent!");
            
        } else if (destinationType.equals("SNOWFLAKE")) {
            System.out.println("Writing to Snowflake...");
            System.out.println("Table: sensor_readings");
            System.out.println("Data: " + transformedData);
            System.out.println("Snowflake insert complete!");
            
        } else {
            throw new IllegalArgumentException("Unknown destination: " + destinationType);
        }
    }
}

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

// Usage
public class Main {
    public static void main(String[] args) {
        List<SensorData> data = List.of(
            new SensorData("sensor-1", 23.5, "2024-01-18T10:00:00"),
            new SensorData("sensor-2", 24.1, "2024-01-18T10:00:01")
        );
        
        DataPipeline pipeline1 = new DataPipeline("JSON", "S3");
        pipeline1.processAndWrite(data);
        
        System.out.println("\n---\n");
        
        DataPipeline pipeline2 = new DataPipeline("CSV", "KAFKA");
        pipeline2.processAndWrite(data);
    }
}