import java.util.ArrayList;
import java.util.List;

public class Coletor {
    public static void main(String[] args) {
        List<Sensor> listaDeSensores = new ArrayList<>();

        listaDeSensores.add(new SensorTemperatura());
        listaDeSensores.add(new SensorUmidade());
        listaDeSensores.add(new SensorVento());
        listaDeSensores.add(new SensorChuva());

        System.out.println("Iniciando coleta de dados");

        for(Sensor s : listaDeSensores) {
            System.out.println("Sensor: " + s.getNomeTipo());
            //se for temperatura, calibra (Override). Se for outro, nao faz nada (default)
            s.realizarManutencao();
            System.out.println("Leitura atual: " + s.lerDados());
        }
    }
}