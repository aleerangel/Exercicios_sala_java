public class Quadrado implements FormaGeometrica {
    private double lado;
    
    public Quadrado(double lado) {
        this.lado = lado;
    }

    @Override 
    public double calcularArea() {
        return lado * lado;
    }
} 