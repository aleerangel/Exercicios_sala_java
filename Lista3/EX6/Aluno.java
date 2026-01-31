public class Aluno implements Autenticavel {
    @Override 
    public boolean autenticar(String usuario, String senha) {
        return usuario.equals("2024001") && !senha.isEmpty();
    }
}