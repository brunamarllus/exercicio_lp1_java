package Questao4_A;

public class Main {
    public static void main(String[] args) {
        ClinicoGeral clinico = new ClinicoGeral("Dra. Ana", "CRM12345");
        Cirurgiao cirurgiao = new Cirurgiao("Dr. Pedro", "CRM67890");

        System.out.println("=== CLÍNICO GERAL ===");
        clinico.exibirDados();
        clinico.atenderPaciente();
        clinico.diagnosticar();

        System.out.println("\n=== CIRURGIÃO ===");
        cirurgiao.exibirDados();
        cirurgiao.atenderPaciente();
        cirurgiao.realizarCirurgia();
    }
}