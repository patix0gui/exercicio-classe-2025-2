public class Moeda {

    private String nome;
    private Double valorReal;

    public Moeda(String nome, Double valorReal) {
        this.nome = nome;
        this.valorReal = valorReal;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getValorReal() {
        return valorReal;
    }

    public void setValorReal(Double valorReal) {
        this.valorReal = valorReal;
    }

    public Double converterParaDolar(Double cotacaoDolar) {
        return this.valorReal / cotacaoDolar;
    }

     public static void main(String[] args) {

        Moeda m1 = new Moeda("Real Brasileiro", 100.0);

        Double cotacao = 5.60; // exemplo fictício
        Double convertido = m1.converterParaDolar(cotacao);

        System.out.println("Moeda: " + m1.getNome());
        System.out.println("Valor em Real: " + m1.getValorReal());
        System.out.println("Valor em Dólar: " + convertido);
    }
}
