public interface Sensor {
    public abstract String lerDados();
    public abstract String getNomeTipo();

    default void realizarManutencao() {
        //implementacao nao necessaria
    }
}