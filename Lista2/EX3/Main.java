public class Main {
    public static void main(String[] args) {
        Funcionario[] funcionarios = new Funcionario[2];
        funcionarios[0] = new Funcionario("Geraldo", 3000.0);
        funcionarios[1] = new Gerente("Alexandre", 5000.0);

        for(Funcionario funcionario : funcionarios) {
            funcionario.exibirDados();
        }
    }
}