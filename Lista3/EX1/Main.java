public class Main {
    public static void main(String[] args) {
        Conectavel[] dispositivos = {new Impressora(), new Scanner(), new Webcam()};

        for(Conectavel dispositivo : dispositivos) {
            dispositivo.conectar();
            dispositivo.desconectar();
        }
    }
}