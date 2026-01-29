public class Gerente extends Funcionario {
    public Gerente(String nome, double salario) {
        super(nome, salario);
    }

    @Override 
    public double calculaSalario() {
        return getSalario() * 1.2;
    }
}