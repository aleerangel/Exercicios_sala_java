public class Comissionado extends Funcionario {
    public Comissionado(String nome, double salarioBase) {
        super(nome, salarioBase);
    }

    @Override
    public double calcularPagamento() {
        return getSalarioBase() * 1.1;
    }
}