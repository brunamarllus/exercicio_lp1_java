package Questao4_A;

public class ClinicoGeral extends Medico {
    public ClinicoGeral(String nome, String crm) {
        super(nome, crm);
    }

    public void diagnosticar() {
        System.out.println(nome + " está fazendo um diagnóstico geral.");
    }
}