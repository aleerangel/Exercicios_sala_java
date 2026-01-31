public class Video implements Executavel {
    @Override 
    public void reproduzir() {
        System.out.println("Reproduzindo video: Casamento.mp4");
    }

    @Override 
    public int getDuracao() {
        return 180;
    }
}