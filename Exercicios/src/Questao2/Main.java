package Questao2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Criando contas:
        ContaBancaria conta1 = new ContaBancaria(1234,"Bruna Oliveia",5000);
        ContaBancaria conta2 = new ContaBancaria(5678,"Jose de lima", 2000);


        int opcao;
        do {

            System.out.println("Escolha uma opçoe: ");
            System.out.println("Saldo - 1");
            System.out.println("Deposito - 2");
            System.out.println("Saque - 3");
            System.out.println("Transferir - 4");
            System.out.println("Sair - 0");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("O saldo da conta é : " + conta1.getSaldo());
                    break;
                case 2:
                    System.out.println("Infomre o valor depositar : ");
                    double valorDeposito = sc.nextDouble();
                    conta1.depositar(valorDeposito);
                    break;
                case 3:
                    System.out.println("Informe o valor que sacar : ");
                    double valorSaque = sc.nextDouble();
                    conta1.sacar(valorSaque);
                    break;
                case 4:
                    System.out.println("Informe Valor trnasferir : ");
                    double valorTransferencia = sc.nextDouble();
                    conta1.transferir(conta2, valorTransferencia);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcao invalida tente novamente ");
            }
        }while (opcao != 0);
        sc.close();
    }
}

