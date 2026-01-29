public class Assalariado extends Funcionario {
    public Assalariado(String nome, double salarioBase) {
        super(nome, salarioBase);
    }

    @Override 
    public double calcularPagamento() {
        return getSalarioBase();
    }
}