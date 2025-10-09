package Questao1;

public class Funcionario {

    private String nome;
    private String matricula;
    private double salarioBruto;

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

    public double getSalarioBruto() {
        return salarioBruto;
    }

    public void setSalarioBruto(double salarioBruto) {
        this.salarioBruto = salarioBruto;
    }

    public double calcularInss() {
        return salarioBruto * 0.15;
    }

    public double calcularSalarioLiquido() {
        return salarioBruto - calcularInss();
    }

    public void exibirContracheque() {

        System.out.println("Matrícula: " + matricula);
        System.out.println("Nome: " + nome);
        System.out.println("Salário Bruto: R$" + salarioBruto);
        System.out.println("Desconto INSS: R$" + calcularInss());
        System.out.println("Salário Líquido: R$" + calcularSalarioLiquido());

    }
}

