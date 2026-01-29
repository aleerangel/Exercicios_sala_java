public class Main {
    public static void main(String[] args) {
        Animal[] animais = new Animal[3];
        animais[0] = new Animal();
        animais[1] = new Humano();
        animais[2] = new Gato();

        for(Animal animal : animais) {
            animal.emitirSom();
        }
    }
}