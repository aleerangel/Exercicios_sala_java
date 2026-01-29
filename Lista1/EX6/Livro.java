public class Livro {
    private String titulo;
    private String autor;

    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public void exibirDados() {
        System.out.println("Titulo: " + titulo + ", Autor: " + autor);
    }

    public static void main(String[] args) {
        Livro livro1 = new Livro("Se nao eu quem vai fazer vc feliz", "Grazi");
        Livro livro2 = new Livro("Sobre a brevidade da vida", "Epicteto");

        livro1.exibirDados();
        livro2.exibirDados();
    }
}