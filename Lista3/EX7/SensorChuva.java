import java.util.Random;

public class SensorChuva implements Sensor {
    @Override
    public String getNomeTipo() {
        return "Pluviômetro";
    }

    @Override 
    public String lerDados() {
        boolean chovendo = new Random().nextBoolean();
        return chovendo ? "Chuva detectada (Moderada)" : "Sem precipitação";
    }
}