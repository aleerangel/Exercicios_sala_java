public class Scanner implements Conectavel {
    @Override
    public void conectar() {
        System.out.println("Scanner conectado.");
    }

    @Override 
    public void desconectar() {
        System.out.println("Scanner desconectado.");
    }
}