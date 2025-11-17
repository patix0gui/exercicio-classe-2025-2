
public class Main {

    public static void main(String[] args) {
        //Moeda 

        Moeda m1 = new Moeda("Real Brasileiro", 100.0);

        Double cotacao = 5.60; // exemplo fictício
        Double convertido = m1.converterParaDolar(cotacao);

        System.out.println("Moeda: " + m1.getNome());
        System.out.println("Valor em Real: " + m1.getValorReal());
        System.out.println("Valor em Dólar: " + convertido);

        //Pessoa 
        Pessoa p1 = new Pessoa("Guilherme ", 25, 1.80);
        p1.falar();

        //Produto
        Produto p = new Produto("Tv", 123.5, 7);
        p.MostraDados();

        //Professor
        Professor prof1 = new Professor("Guilherme", "Programação Orientada a Objetos", 60);
        prof1.darAula();

        //Funcionario
        Funcionario f1 = new Funcionario("Guilherme", " Programador full-stack pleno", 9999.9);
        f1.dadosFuncionario();
        f1.aumentarSalario();
        f1.dadosFuncionario();

        //ContaBancaria
        BankAccount acc1 = new BankAccount(243124, "Guilherme", 9999.9);
        acc1.mostraSaldo();
        acc1.depositar(555.0);
        acc1.mostraSaldo();

        //Calculadora
        Calculadora calc = new Calculadora(20.0, 5.0);

        System.out.println("Soma: " + calc.somar());
        System.out.println("Subtração: " + calc.subtrair());
        System.out.println("Multiplicação: " + calc.multiplicar());
        System.out.println("Divisão: " + calc.dividir());

        //Computador
        Computador pc1 = new Computador("Guilherme", "Asus", "Ryzen 7 7500 x", "Cursair 16gb");
        pc1.ligar();

        //Conversor de Temperatura
        ConversorTemperatura conv = new ConversorTemperatura(30.0, 86.0);

        System.out.println("30°C em Fahrenheit: " + conv.celsiusToFahrenheit());
        System.out.println("86°F em Celsius: " + conv.fahrenheitToCelsius());

        //Aluno
        Aluno aluno1 = new Aluno("Guilherme", "734efwr", 9.0, 9.0);
        aluno1.dadosAluno();

    }

}
