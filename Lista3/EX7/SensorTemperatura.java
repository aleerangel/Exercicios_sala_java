public class SensorTemperatura implements Sensor {
    @Override 
    public String getNomeTipo() {
        return "Termometro Digital";
    }

    @Override 
    public String lerDados() {
        return "27.5 °C";
    }

    @Override
    public void realizarManutencao() {
        System.out.println(">>> Calibrando termômetro... Concluído.");
    }
}