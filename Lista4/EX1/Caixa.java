public class Caixa<T> {
    private T objeto;

    public void guardar(T obj) {
        objeto = obj;
    }

    public T pegar() {
        return objeto;
    }
}