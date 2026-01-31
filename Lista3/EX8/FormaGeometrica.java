public interface FormaGeometrica {
    double calcularArea();
    default void imprimir() {
        System.out.println("Area do " + this.getClass().getSimpleName() + ": " + calcularArea());
    }
}