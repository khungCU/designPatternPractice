public class SnowflakeDestinationStrategy implements DestinationStrategy {
    @Override
    public void write(String data) {
        System.out.println("Writing to Snowflake...");
        System.out.println("Table: sensor_readings");
        System.out.println("Data: " + data);
        System.out.println("Snowflake insert complete!");
    }
}
