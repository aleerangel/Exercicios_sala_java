public class Livro implements Consultavel {
    @Override
    public void abrir() {
        System.out.println("Abrindo livro...");
    }

    @Override
    public boolean buscar(String palavra) {
        return true;
    } 

    @Override
    public int getPaginas() {
        return 350;
    }
}