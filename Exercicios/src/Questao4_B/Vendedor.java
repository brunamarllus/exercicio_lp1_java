package Questao4_B;

import java.util.ArrayList;

public class Vendedor {
    private String nome;
    private String matricula;
    private ArrayList<Pedido> pedidosEmitidos = new ArrayList<>();

    public Vendedor(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    public void emitirPedido(Pedido pedido) {
        pedidosEmitidos.add(pedido);
    }

    public void exibirPedidosEmitidos() {
        System.out.println("Pedidos emitidos por " + nome + ":");
        for (Pedido p : pedidosEmitidos) {
            p.exibirDados();
        }
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }
}
