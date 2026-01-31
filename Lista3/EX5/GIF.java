public class GIF implements Executavel {
    @Override 
    public void reproduzir() {
        System.out.println("Reproduzindo GIF: macaquinho");
    }

    @Override 
    public int getDuracao() {
        return 3;
    }
}