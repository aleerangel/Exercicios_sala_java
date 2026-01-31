public class Boleto implements MetodoPagamento {
    @Override 
    public boolean autorizar(double valor) {
        if(valor >= 10.0) {
            System.out.println("Boleto: PDF gerado para o valor de R$" + valor + ".");
            return true;
        }
        System.out.println("Boleto: Valor mínimo para emissão não atingido.");
        return false;
    }
}