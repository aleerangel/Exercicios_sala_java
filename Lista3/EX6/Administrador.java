public class Administrador implements Autenticavel {
    @Override
    public boolean autenticar(String usuario, String senha) {
        return usuario.equals("admin") && senha.length() >= 8 && senha.contains("@");
    }
}