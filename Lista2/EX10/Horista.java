public class Horista extends Funcionario {
    private int horasTrabalhadas;
    private double valorHora;

    public Horista(String name, int horasTrabalhadas, double valorHora) {
        super(name);
        this.horasTrabalhadas = horasTrabalhadas; 
        this.valorHora = valorHora;
    }

    @Override 
    public double calcularPagamento() {
        return horasTrabalhadas * valorHora;
    }
}