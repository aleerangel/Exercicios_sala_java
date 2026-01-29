public class Main {
    public static void main(String[] args) {
        Figura[] figuras = new Figura[2];
        figuras[0] = new Quadrado(10.0);
        figuras[1] = new Circulo(10.0);

        for(Figura figura : figuras) {
            System.out.println("Area: " + figura.calcularArea());
        }
    }
}