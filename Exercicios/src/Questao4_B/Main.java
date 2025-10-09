package Questao4_B;

public class Main {
    public static void main(String[] args) {
        Cliente c1 = new Cliente("Bruna Oliveira", "111.222.333-44");
        Cliente c2 = new Cliente("Andre Soares", "555.666.777-88");

        Vendedor v1 = new Vendedor("Carlos Mendes", "V001");
        Vendedor v2 = new Vendedor("Juliana Rocha", "V002");

        Pedido p1 = new Pedido(1001, "08/10/2025", 1200.50, c1, v1);
        Pedido p2 = new Pedido(1002, "08/10/2025", 890.00, c1, v2);
        Pedido p3 = new Pedido(1003, "09/10/2025", 450.75, c2, v1);

        c1.exibirPedidos();
        c2.exibirPedidos();
        v1.exibirPedidosEmitidos();
        v2.exibirPedidosEmitidos();
    }
}
