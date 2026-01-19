public class KafkaDestinationStrategy implements DestinationStrategy {
    @Override
    public void write(String data) {
        System.out.println("Writing to Kafka topic...");
        System.out.println("Topic: sensor-data");
        System.out.println("Data: " + data);
        System.out.println("Kafka message sent!");
    }
}
