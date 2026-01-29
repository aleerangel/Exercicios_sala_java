public class Main {
    public static void main(String[] args) {
        Funcionario[] funcionarios = new Funcionario[3];
        funcionarios[0] = new Assalariado("Geraldo", 1000.0);
        funcionarios[1] = new Comissionado("Alexandre", 1000.0);
        funcionarios[2] = new Horista("Heitor", 20, 50.0);

        for(Funcionario funcionario : funcionarios) {
            System.out.println("Pagamento do " + funcionario.getNome() + ": $" + funcionario.calcularPagamento());
        }
    }
}