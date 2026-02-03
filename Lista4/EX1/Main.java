public class Main {
    public static void main(String[] args) {
        Caixa<String> caixaDeTexto = new Caixa<>();
        caixaDeTexto.guardar("Teste");
        String texto = caixaDeTexto.pegar();
        System.out.println(texto);

        Caixa<Integer> caixaDeNumero = new Caixa<>();
        caixaDeNumero.guardar(10);
        Integer numero = caixaDeNumero.pegar();
        System.out.println(numero);
    }
}