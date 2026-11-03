package exercicio06.teste;

import exercicio06.dominio.Ingresso;
import exercicio06.dominio.IngressoMeia;
import exercicio06.dominio.IngressoVIP;

import java.util.ArrayList;
import java.util.Scanner;

public class VendaIngressos {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Ingresso> ingressos = new ArrayList<>();

        while (true) {
            System.out.println("Digite o tipo de ingresso que deseja comprar (1 - VIP / 2- Meia / 0 - SAIR): ");
            int opcao = input.nextInt();
            System.out.println("========================================");
            input.nextLine();

            if (opcao == 1) {
                System.out.println("Nome do evento: ");
                String nomeEvento = input.nextLine();
                System.out.println("Preço base: R$ ");
                double precoBase = input.nextDouble();
                input.nextLine();
                System.out.println("Valor do camarote: R$ ");
                double valorCamarote = input.nextDouble();
                input.nextLine();
                System.out.println("Tem open bar? (true/false): ");
                boolean temOpenBar = input.nextBoolean();
                input.nextLine();

                IngressoVIP ingressoVIP = new IngressoVIP(nomeEvento, precoBase, valorCamarote, temOpenBar);
                ingressos.add(ingressoVIP);

            } else if (opcao == 2) {
                System.out.println("Nome do evento: ");
                String nomeEvento = input.nextLine();
                System.out.println("Preço base: R$ ");
                double precoBase = input.nextDouble();
                input.nextLine();
                System.out.println("Documento: ");
                String documentoComprobatorio = input.nextLine();
                System.out.println("Percentual de desconto (em decimal (0,1, 0,2, etc)): ");
                double percentualDesconto = input.nextDouble();;

                IngressoMeia ingressoMeia = new IngressoMeia(nomeEvento, precoBase, documentoComprobatorio, percentualDesconto);
                ingressos.add(ingressoMeia);

            } else {
                break;
            }
        }

        System.out.println("Ingressos vendidos: ");
        for (Ingresso ingresso : ingressos) {
            ingresso.exibirDados();
            System.out.println("Preço final: R$ " + ingresso.calcularPrecoFinal());
            System.out.println("========================================");
        }
    }
}
