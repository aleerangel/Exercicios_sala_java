public class NPCNeutro implements ModuloIA {
    @Override 
    public void atualizar(int frame) {
        if(frame % 2 == 0) {
            System.out.println("[NPC] Trabalhando na plantação (Dia).");
        } else {
            System.out.println("[NPC] Dormindo na taverna (Noite).");
        }
    }
}