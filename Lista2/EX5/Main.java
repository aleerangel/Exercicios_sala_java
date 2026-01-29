public class Main {
    public static void main(String[] args) {
        Veiculo[] veiculos = new Veiculo[2];
        veiculos[0] = new Carro("toyota", 2005);
        veiculos[1] = new Moto("yamaha", 2020);

        for(Veiculo veiculo : veiculos) {
            veiculo.acelerar();
        }
    }
}