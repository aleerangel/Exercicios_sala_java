public class Retangulo implements FormaGeometrica {
    private double largura;
    private double altura;
    
    public Retangulo(double largura, double altura) {
        this.largura = largura;
        this.altura = altura;
    }

    @Override 
    public double calcularArea() {
        return largura * altura;
    }

    @Override 
    public void imprimir() {
        System.out.println("Relatorio do retangulo");
        System.out.println("Largura: " + largura + " | Altura: " + altura);
        System.out.println("Area Total: " + calcularArea());
    }
}