public class Impressora implements Conectavel {
    @Override
    public void conectar() {
        System.out.println("Impressora conectada.");
    }

    @Override 
    public void desconectar() {
        System.out.println("Impressora desconectada.");
    }
}