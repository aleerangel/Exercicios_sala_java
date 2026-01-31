public class Professor implements Autenticavel {
    @Override
    public boolean autenticar(String usuario, String senha) {
        return usuario.equals("prof_java") && senha.equals("1234");
    }
}