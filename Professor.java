public class Professor {

    private String nome;
    private String disciplina;
    private Integer cargaHoraria;

    public Professor(String nome, String disciplina, Integer cargaHoraria) {
        this.nome = nome;
        this.disciplina = disciplina;
        this.cargaHoraria = cargaHoraria;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public Integer getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(Integer cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public void darAula() {
        System.out.println("O professor " + this.nome +
                " está dando aula de " + this.disciplina +
                " por " + this.cargaHoraria + " horas.");
    }

}
