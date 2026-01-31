public class RoboSoldador implements Movimentavel, Operavel {
    @Override
    public void moverPara(double x, double y) {
        System.out.println("Robô Soldador indo para as coordenadas " + x + ", " + y);
    }

    @Override 
    public void executarOperacao(String nome) {
        System.out.println("Robô Soldador executando solda: " + nome);
    }
}   