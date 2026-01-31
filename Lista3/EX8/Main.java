import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<FormaGeometrica> formas = new ArrayList<>();

        formas.add(new Quadrado(4));
        formas.add(new Triangulo(3, 6));
        formas.add(new Circulo(2.5));
        formas.add(new Retangulo(5, 10));

        for(FormaGeometrica f : formas) {
            f.imprimir();
            System.out.println();
        }
    }
}
