public class Biblioteca {
    public static void processar(Consultavel[] itens) {
        for(Consultavel item : itens) {
            item.abrir();
            System.out.println("Numero de paginas: " + item.getPaginas());
        }
    }
}