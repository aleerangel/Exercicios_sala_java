public clas Aluno {
    private String nome;
    private double nota;

    public Aluno(String nome, double nota) {
        this.nome = nome;
        if(nota < 0 || nota > 10) {
            this.nota = 0.0;
        } else {
            this.nota = nota;
        }
    }
}