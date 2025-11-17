
public class Funcionario {

    private String nome;
    private String cargo;
    private Double salario = 0.0;

    public Funcionario(String nome, String cargo, Double salario) {
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }


    public void aumentarSalario() {
        this.salario += (salario / 100) * 7.5;
        System.out.println("Aumento de 7.5%: " + this.salario);
    }

    public void dadosFuncionario() {
        System.out.println("Nome: " + this.nome + " cargo: " + this.cargo + " salario: $" + this.salario);
    }

}
