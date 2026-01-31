public class ServicoAssinatura implements ItemVenda {
    private String nome;
    private double valorMensal;
    private boolean isPlanoAnual;

    public ServicoAssinatura(String nome, double valorMensal, boolean isPlanoAnual) { 
        this.nome = nome;
        this.valorMensal = valorMensal;
        this.isPlanoAnual = isPlanoAnual;
    }

    @Override 
    public double getPreco() {
        if(isPlanoAnual) {
            return valorMensal * 10;
        } else {
            return valorMensal;
        }
    }
    
    @Override
    public String toString() {
        return nome;
    } 
}