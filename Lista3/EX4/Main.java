public class Main {
    public static void main(String[] args) {
        RoboSoldador soldador = new RoboSoldador();
        RoboTransportador transportador = new RoboTransportador();
        RoboMontagem montagem = new RoboMontagem();

        Movimentavel[] vetorMoveis = new Movimentavel[2];
        Operavel[] vetorOperarios = new Operavel[2];

        vetorMoveis[0] = soldador;
        vetorMoveis[1] = transportador;

        vetorOperarios[0] = soldador;
        vetorOperarios[1] = montagem;

        Controlador ctrl = new Controlador();
        ctrl.gerenciarMovimento(vetorMoveis);
        ctrl.gerenciarOperacao(vetorOperarios);
    }
}