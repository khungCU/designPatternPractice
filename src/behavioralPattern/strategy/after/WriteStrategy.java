import java.util.List;

public interface WriteStrategy {
    String transform(List<SensorData> data);
}
