import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<AparelhoSonoro> aparelhos = new ArrayList<>();
        Radio radio = new Radio();
        TocaFitas tocaFitas = new TocaFitas();
        aparelhos.add(radio);
        aparelhos.add(tocaFitas);
        aparelhos.add(new TocaFitas());
        
        for(AparelhoSonoro aparelho : aparelhos) {
            aparelho.som();
        }

        for(int i = aparelhos.size() - 1; i >= 0; i--) {
            if(aparelhos.get(i) instanceof TocaFitas) {
                aparelhos.remove(i);
            } 
        }

        for(AparelhoSonoro aparelho : aparelhos) {
            aparelho.som();
        }

    }
}