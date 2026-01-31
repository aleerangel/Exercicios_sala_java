import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Autenticavel> usuariosDoSistema = new ArrayList<>();

        usuariosDoSistema.add(new Administrador());
        usuariosDoSistema.add(new Professor());
        usuariosDoSistema.add(new Aluno());

        String loginTentativa = "admin";
        String senhaTentativa = "senhaForte@123";

        System.out.println("Iniciando autenticacao \n");

        for(Autenticavel usuario : usuariosDoSistema) {
            boolean sucesso = usuario.autenticar(loginTentativa, senhaTentativa);

            System.out.println("Classe: " + usuario.getClass().getSimpleName());
            System.out.println("Autenticado? " + (sucesso? "SIM" : "NAO"));
            System.out.println();
        }
    }
}