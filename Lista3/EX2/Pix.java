public class Pix implements MetodoPagamento {
    @Override 
    public boolean autorizar(double valor) {
        System.out.println("Pix: Pagamento de R$" + valor + " autorizado via QR Code.");
        return true;
    }
}