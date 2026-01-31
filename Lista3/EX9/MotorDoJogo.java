import java.util.ArrayList;
import java.util.List;

public class MotorDoJogo {
    public static void main(String[] args) {
        List<ModuloIA> entidades = new ArrayList<>();
        entidades.add(new Inimigo());
        entidades.add(new Aliado());
        entidades.add(new NPCNeutro());

        System.out.println("Jogo iniciado"); 

        for(int frame = 1; frame <= 15; frame++) {
            System.out.println("---Frame " + frame + "---");

            for(ModuloIA entidade : entidades) {
                entidade.atualizar(frame);
            }

            System.out.println("");

            try {Thread.sleep(500); } catch (Exception e) {}
        }
    }
}