public class SistemaPagamento {
    public static void processarPagamento(MetodoPagamento metodo, double valor) {
        System.out.println("Iniciando processamento...");
        if(metodo.autorizar(valor)) {
            System.out.println("Sucesso: Transação concluída.\n");
        } else {
            System.out.println("Erro: Falha na autorização.\n");
        }
    }

    public static void main(String[] args) {
        MetodoPagamento meuCartao = new CartaoCredito();
        MetodoPagamento meuPix = new Pix();
        MetodoPagamento meuBoleto = new Boleto();

        processarPagamento(meuCartao, 250.0);
        processarPagamento(meuPix, 50.0);
        processarPagamento(meuBoleto, 5.0);
    }
}