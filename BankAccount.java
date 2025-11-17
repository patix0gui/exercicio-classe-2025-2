
public class BankAccount {

    private Integer numero;
    private String titular;
    private Double saldo = 0.0;

    public BankAccount(Integer numero, String titular, Double saldo) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }


    public void depositar(Double depositValue) {
        this.saldo += depositValue;
    }

    public void sacar(Double withdrawValue) {
        this.saldo -= withdrawValue;
    }

    public void mostraSaldo() {
        System.out.println("N titular: " + this.titular + " Nome: " + this.titular + " Saldo: $" + this.saldo);
    }

   

}
