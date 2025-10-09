package Questao4_A;

public class Medico {
    protected String nome;
    protected String crm;

    public Medico(String nome, String crm) {
        this.nome = nome;
        this.crm = crm;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("CRM: " + crm);
    }

    public void atenderPaciente() {
        System.out.println(nome + " está atendendo um paciente...");
    }
}
