public class Webcam implements Conectavel {
    @Override
    public void conectar() {
        System.out.println("Webcam conectada.");
    }

    @Override 
    public void desconectar() {
        System.out.println("Webcam desconectada.");
    }
}