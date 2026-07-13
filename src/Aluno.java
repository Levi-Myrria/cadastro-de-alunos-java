public class Aluno {
    //criar propriedades
    private String nome;
    private String matricula;
    private double[] notas;

    public Aluno(String nome, String matricula, int numeroDeNotas){
        this.nome = nome;
        this.matricula = matricula;
        this.notas = new double[numeroDeNotas];
    }

    public String getNome() {
        return nome;
    }
}
