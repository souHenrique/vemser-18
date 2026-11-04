package exercicio04.teste;

import exercicio04.dominio.ContaCorrente;
import exercicio04.dominio.ContaPoupanca;

import java.util.Scanner;

public class Banco {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double valor;

        ContaCorrente contaCorrente = new ContaCorrente("Luffy", 12345, 1000.0, 200);
        ContaPoupanca contaPoupanca = new ContaPoupanca("Zoro", 54321, 2000.0);

        System.out.println("Conta corrente: ");
        System.out.println("Titular: " + contaCorrente.getTitular());
        System.out.println("Número da conta: " + contaCorrente.getNumeroConta());
        System.out.println("Saldo: R$ " + contaCorrente.getSaldo());
        System.out.println("Limite a descoberto: " + contaCorrente.getLimiteSaqueADescoberto());

        System.out.println("===================================================");

        System.out.println("Conta poupança: ");
        System.out.println("Titular: " + contaPoupanca.getTitular());
        System.out.println("Número da conta: " + contaPoupanca.getNumeroConta());
        System.out.println("Saldo: R$ " + contaPoupanca.getSaldo());

        System.out.println("===================================================");

        System.out.println("Saque conta corrente: ");
        valor = input.nextDouble();
        input.nextLine();
        contaCorrente.sacar(valor);
        System.out.println("Novo saldo conta corrente: " + contaCorrente.getSaldo());

        System.out.println("===================================================");

        System.out.println("Saque conta poupança: ");
        valor = input.nextDouble();
        input.nextLine();
        contaPoupanca.sacar(valor);
        System.out.println("Novo saldo conta corrente: " + contaPoupanca.getSaldo());

        System.out.println("===================================================");

        System.out.println("Rendimento conta poupança: ");
        contaPoupanca.renderRendimento(20);
        System.out.println("Novo saldo conta corrente: " + contaPoupanca.getSaldo());
    }
}
