
public class Aluno {

    private String nome;
    private String matricula;
    private Double n1, n2 = 0.0;

    public Aluno(String nome, String matricula, Double n1, Double n2) {
        this.nome = nome;
        this.matricula = matricula;
        this.n1 = n1;
        this.n2 = n2;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Double getN1() {
        return n1;
    }

    public void setN1(Double n1) {
        this.n1 = n1;
    }

    public Double getN2() {
        return n2;
    }

    public void setN2(Double n2) {
        this.n2 = n2;
    }

    public Double mediaFinal() {
        return (this.n1 + this.n2) / 2;
    }

    public void dadosAluno() {
        System.out.println(" Nome: " + this.nome + " matricula: " + this.matricula + " media final: " + mediaFinal());
    }

    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Guilherme", "734efwr", 9.0, 9.0);
        aluno1.dadosAluno();
    }

}
