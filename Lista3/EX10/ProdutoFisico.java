public class ProdutoFisico implements Descontavel {
    private String nome;
    private double preco;

    public ProdutoFisico(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override 
    public double getPreco() {
        return preco;
    }

    @Override 
    public double getPrecoComDesconto() {
        return preco * 0.9;
    }

    @Override 
    public String toString() {
        return nome;
    }
}