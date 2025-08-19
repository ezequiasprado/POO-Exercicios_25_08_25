package aula1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//        String nome; //"Filipe"
//        Conta conta;
//        //construir um objeto conta
//        conta = new Conta();
//        //Setter
//        conta.setNumero(01);
//        conta.setTitular("Filipe");
//        conta.setSaldo(110000);
//        conta.imprimirDados();
//
//        //criar uma conta2
//        //pedir para o usuario digitar os dados
//        Conta conta2;
//        conta2 = new Conta();
//        //chamado um método construtor de conta
//        System.out.println("Digite o numero da conta:");
//        conta2.setNumero(scanner.nextInt());
//        System.out.println("Digite o titular da conta:");
//        conta2.setTitular(scanner.next());
//        conta2.setSaldo(0);
//        conta2.depositar();
//        conta2.imprimirDados();

        Cliente cliente = new Cliente();
        System.out.println("Nome:");
        cliente.setNome(scanner.next());
        System.out.println("Cpf:");
        cliente.setCpf(scanner.next());
        System.out.println("Email:");
        cliente.setEmail(scanner.next());
        System.out.println("Senha:");
        cliente.setSenha(scanner.next());
        System.out.println("Telefone:");
        cliente.setTelefone(scanner.next());
        System.out.println("Data de Nascimento:");
        cliente.setDataNascimento(scanner.next());
        System.out.println(cliente.toString());
        //cliente1
        Cliente cliente1 = new Cliente();
        cliente1.formulario();
        System.out.println(cliente1.toString());

        Cliente cliente2 = new Cliente();
        cliente2.formulario();
        System.out.println(cliente2.toString());

    }
}
