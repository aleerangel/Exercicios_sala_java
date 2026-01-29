public class Cliente {
    
    class Endereco {
        String rua;
        String cidade;
    }

    String nome;
    Endereco endereco;

    public Cliente(String nome, String rua, String cidade) {
        this.nome = nome;
        endereco = new Endereco();
        endereco.rua = rua;
        endereco.cidade = cidade;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Rua: " + endereco.rua);
        System.out.println("Cidade: " + endereco.cidade);
    }

    public static void main(String[] args) {
        Cliente c1 = new Cliente("Alexandre", "Dr Wanderley", "Alegre");
        c1.exibirDados();
    }
}