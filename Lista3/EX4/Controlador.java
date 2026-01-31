public class Controlador {
    public void gerenciarMovimento(Movimentavel[] movimentaveis) {
        for(Movimentavel movimentavel : movimentaveis) {
            movimentavel.moverPara(10.5, 20.0);
        }
    }

    public void gerenciarOperacao(Operavel[] operaveis) {
        for(Operavel operavel : operaveis) {
            operavel.executarOperacao("Peca X");
        }
    }
}