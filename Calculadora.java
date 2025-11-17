public class Calculadora {

    private Double n1;
    private Double n2;

    public Calculadora(Double n1, Double n2) {
        this.n1 = n1;
        this.n2 = n2;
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

    public Double somar() {
        return this.n1 + this.n2;
    }

    public Double subtrair() {
        return this.n1 - this.n2;
    }

    public Double multiplicar() {
        return this.n1 * this.n2;
    }

    public Double dividir() {
        if (this.n2 == 0) {
            System.out.println("Erro: divisão por zero!");
            return null;
        }
        return this.n1 / this.n2;
    }

   
}
