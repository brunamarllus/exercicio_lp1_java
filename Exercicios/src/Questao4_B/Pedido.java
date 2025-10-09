package Questao4_B;

public class Pedido {
    private int numero;
    private String data;
    private double valorTotal;
    private Cliente cliente;
    private Vendedor vendedor;

    public Pedido(int numero, String data, double valorTotal, Cliente cliente, Vendedor vendedor) {
        this.numero = numero;
        this.data = data;
        this.valorTotal = valorTotal;
        this.cliente = cliente;
        this.vendedor = vendedor;

        // Vincula automaticamente o pedido ao cliente e vendedor
        cliente.adicionarPedido(this);
        vendedor.emitirPedido(this);
    }

    public void exibirDados() {
        System.out.println("\n=== DADOS DO PEDIDO ===");
        System.out.println("Número: " + numero);
        System.out.println("Data: " + data);
        System.out.println("Valor total: R$ " + valorTotal);
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Vendedor: " + vendedor.getNome());
    }
}