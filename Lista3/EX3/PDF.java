public class PDF impelements Consultavel {
    @Override
    public void abrir() {
        System.out.println("Abrindo PDF...");
    }

    @Override 
    public boolean buscar(String palavra) {
        return true;
    }

    @Override
    public int getPaginas() {
        return 20;
    }
}