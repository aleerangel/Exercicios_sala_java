public class Inimigo implements ModuloIA {
    @Override
    public void atualizar(int frame) {
        if (frame < 5) {
            System.out.println("[INIMIGO] Patrulhando área... (Procurando jogador)");
        } else if (frame < 10) {
            System.out.println("[INIMIGO] !!! JOGADOR AVISTADO !!! Atirando!");
        } else {
            System.out.println("[INIMIGO] Recarregando arma (Cansado)...");
        }
    }
}