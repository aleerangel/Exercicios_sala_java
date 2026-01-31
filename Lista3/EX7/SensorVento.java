public class SensorVento implements Sensor {
    @Override
    public String getNomeTipo() {
        return "Anemômetro";
    }

    @Override
    public String lerDados() {
        return "15 km/h - Direção NE";
    }
}