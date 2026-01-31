public class CartaoCredito implements MetodoPagamento {
    private double limite = 5000.0;

    @Override 
    public boolean autorizar(double valor) {
        if(valor <= limite) {
            System.out.println("Cartão de Crédito: Pagamento de R$" + valor + " autorizado.");
            return true;
        }
        System.out.println("Cartão de Crédito: Limite insuficiente.");
        return false;
    }
}