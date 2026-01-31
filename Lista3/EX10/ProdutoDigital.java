public class ProdutoDigital implements ItemVenda {
    private String nome;
    private double preco;

    public ProdutoDigital(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override 
    public double getPreco() {
        return preco;
    }

    @Override 
    public String toString() {
        return nome;
    }
}