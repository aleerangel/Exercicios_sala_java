public class SensorUmidade implements Sensor {
    @Override
    public String getNomeTipo() {
        return "Higrômetro";
    }

    @Override
    public String lerDados() {
        return "65% UR";
    }
}