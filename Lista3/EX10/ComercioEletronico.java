import java.util.ArrayList;
import java.util.List;

public class ComercioEletronico {
    public static void main(String[] args) {
        List<ItemVenda> carrinho = new ArrayList<>();

        carrinho.add(new ProdutoFisico("Teclado Mecânico", 300.00));
        carrinho.add(new ProdutoDigital("E-book Java Expert", 50.00));
        carrinho.add(new ServicoAssinatura("Spotify", 20.00, false));
        carrinho.add(new ServicoAssinatura("HBO Max", 30.00, true));

        double totalCarrinho = 0;

        for(ItemVenda item : carrinho) {
            double valorFinal;
            String observacao;

            if (item instanceof Descontavel) {
                valorFinal = ((Descontavel) item).getPrecoComDesconto();
                observacao = " [Desconto Aplicado]";
            } else {
                valorFinal = item.getPreco();
                if(item instanceof ServicoAssinatura) {
                    observacao = " [Regra Própria do Serviço]";
                } else {
                    observacao = " [Preço Cheio]";
                }
            }

            totalCarrinho += valorFinal;

            System.out.printf("Item: %-25s | Valor: R$ %8.2f %s\n", item.toString(), valorFinal, observacao);
        }

        System.out.println();
        System.out.println("Total a pagar: " + totalCarrinho);
    }
}