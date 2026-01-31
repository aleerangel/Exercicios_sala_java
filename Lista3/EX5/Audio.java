public class Audio implements Executavel {
    @Override 
    public void reproduzir() {
        System.out.println("Reproduzindo audio: 39832i.mp3");
    }

    @Override 
    public int getDuracao() {
        return 60;
    }
}