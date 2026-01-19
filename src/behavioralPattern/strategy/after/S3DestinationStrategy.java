public class S3DestinationStrategy implements DestinationStrategy {
    @Override
    public void write(String data) {
        System.out.println("Writing to S3 bucket...");
        System.out.println("Uploading file: data.json");
        System.out.println("Data: " + data);
        System.out.println("S3 upload complete!");
    }
}
