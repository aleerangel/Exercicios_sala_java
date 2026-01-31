public class Midias {
    public static void executar(Executavel[] executaveis) {
        for(Executavel executavel : executaveis) {
            executavel.reproduzir();
            System.out.println("Duracao: " + executavel.getDuracao() + " segundos");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Executavel[] executaveis = {new Audio(), new Video(), new GIF()};
        executar(executaveis);
    }
}