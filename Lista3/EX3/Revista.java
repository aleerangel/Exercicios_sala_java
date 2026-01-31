public class Revista implements Consultavel{
    @Override 
    public void abrir() {
        System.out.println("Abrindo revista..."); 
    }

    @Override
    public boolean buscar(String palavra) {
        return true;
    }

    @Override
    public int getPaginas() {
        return 40;
    } 
}