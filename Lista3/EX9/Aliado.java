public class Aliado implements ModuloIA {
    @Override 
    public void atualizar(int frame) {
        if(frame % 3 == 0) {
            System.out.println("[ALIADO] >> Soltando feitiço de CURA! <<");
        } else {
            System.out.println("[ALIADO] Protegendo retaguarda.");
        }
    }
}