package aula1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nome; //"Filipe"
        Conta conta;
        //construir um objeto conta
        conta = new Conta();
        conta. = 01;
        conta.titular = "Filipe";
        conta.saldo = 110000;
        conta.imprimirDados();

        //criar uma conta2
        //pedir para o usuario digitar os dados
        Conta conta2;
        conta2 = new Conta();
        //chamado um método construtor de conta
        System.out.println("Digite o numero da conta:");
        conta2.numero = scanner.nextInt();
        System.out.println("Digite o titular da conta:");
        conta2.titular = scanner.next();
        conta2.saldo=0;
        conta2.depositar();
        conta2.imprimirDados();



    }
}
