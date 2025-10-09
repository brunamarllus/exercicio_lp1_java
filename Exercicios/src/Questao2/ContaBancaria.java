package Questao2;

public class ContaBancaria {
    private int numeroConta;
    private String titular;
    private double saldo = 0;

    public ContaBancaria(int numeroConta, String titular, double saldo) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = saldo;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void consultarSaldo(){
        System.out.println("Saldo: R$" + saldo);
    }

    public void depositar(double valor){
        this.saldo = saldo + valor;
    }

    public boolean sacar(double valor){
        if(saldo >= valor){
            this.saldo = saldo - valor;
            return true;
        }else{
            System.out.println("Saldo insuficiente");
            return false;
        }
    }

    public void transferir(ContaBancaria destino, double valor){
        boolean sacou = sacar(valor);
        if(sacou){
            destino.depositar(valor);
        }else{
            System.out.println("Saldo insuficiente");
        }

    }
}
