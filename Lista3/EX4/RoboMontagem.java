public class RoboMontagem implements Operavel {
    @Override
    public void executarOperacao(String nome) {
        System.out.println("Braço de Montagem montando peça: " + nome);
    }
}