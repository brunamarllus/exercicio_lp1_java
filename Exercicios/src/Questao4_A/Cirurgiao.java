package Questao4_A;

public class Cirurgiao extends Medico {
    public Cirurgiao(String nome, String crm) {
        super(nome, crm);
    }

    public void realizarCirurgia() {
        System.out.println(nome + " está realizando uma cirurgia.");
    }
}
