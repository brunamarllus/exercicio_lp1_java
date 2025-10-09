package Questao1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Funcionario f = new Funcionario();
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe seu nome");
        String nome = sc.next();

        System.out.println("Informe sua matricula");
        String matricula = sc.next();

        System.out.println("Informe seu salario");
        Double salario = sc.nextDouble();

        f.setNome(nome);
        f.setMatricula(matricula);
        f.setSalarioBruto(salario);

        f.calcularInss();
        f.calcularSalarioLiquido();
        f.exibirContracheque();









    }
}
