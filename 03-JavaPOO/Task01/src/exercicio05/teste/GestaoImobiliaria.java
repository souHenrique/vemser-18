package exercicio05.teste;

import exercicio05.dominio.Apartamento;
import exercicio05.dominio.Casa;
import exercicio05.dominio.Imovel;

import java.util.Scanner;

public class GestaoImobiliaria {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Imovel[] portfolio = new Imovel[2];
        int opcao;

        for (int i = 0; i < portfolio.length; i++) {
            while (true) {
                System.out.println("============================================================");
                System.out.print("Deseja cadastrar um Apartamento ou uma Casa? [1 - Apartamento] / [2 - Casa]: ");
                opcao = input.nextInt();
                input.nextLine();
                if (opcao == 1 || opcao == 2) {
                    break;
                } else {
                    System.out.println("Opção inválida, tente novamente...");
                }
            }
            if (opcao == 1) {
                System.out.println("Cadastrar Apartamento: ");
                System.out.print("Endereço: ");
                String endereco = input.nextLine();
                System.out.print("Área total: ");
                double areaTotal = input.nextDouble();
                input.nextLine();
                System.out.print("Valor base do aluguel: R$ ");
                double valorBaseAluguel = input.nextDouble();
                input.nextLine();
                System.out.print("Número do andar: ");
                int numeroAndar = input.nextInt();
                input.nextLine();
                System.out.print("Valor do condomínio: ");
                double valorCondominio = input.nextDouble();
                input.nextLine();

                Apartamento apartamento = new Apartamento(endereco, areaTotal, valorBaseAluguel, numeroAndar, valorCondominio);
                portfolio[i] = apartamento;
            } else {
                System.out.println("Cadastrar Casa: ");
                System.out.print("Endereço: ");
                String endereco = input.nextLine();
                System.out.print("Área total: ");
                double areaTotal = input.nextDouble();
                input.nextLine();
                System.out.print("Valor base do aluguel: R$ ");
                double valorBaseAluguel = input.nextDouble();
                input.nextLine();
                System.out.print("Tamanho do quintal: ");
                double tamanhoQuintal = input.nextDouble();
                input.nextLine();
                System.out.print("Possui piscina (true/false): ");
                boolean possuiPiscina = input.nextBoolean();
                input.nextLine();

                Casa casa = new Casa(endereco, areaTotal, valorBaseAluguel, tamanhoQuintal, possuiPiscina);
                portfolio[i] = casa;
            }
        }
        System.out.println("===========================================");
        System.out.println("Imóveis disponíveis: ");
        System.out.println("===========================================");
        for (Imovel imovel : portfolio) {
            imovel.exibirDados();
            System.out.println("Valor real do imóvel: R$ " + imovel.calcularValorTotalLocacao());
            System.out.println("===========================================");
        }
    }
}
