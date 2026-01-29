public class Carro {
    private String marca;
    private String modelo;
    private int ano;

    public Carro() {}

    public Carro(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public static void main(String[] args) {
        Carro c1 = new Carro();
        Carro c22 = new Carro("toyota", "supra", 2005);
    }
}