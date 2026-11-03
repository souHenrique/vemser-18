package exercicio05.teste;

import exercicio05.dominio.Apartamento;
import exercicio05.dominio.Casa;
import exercicio05.dominio.Imovel;

import java.util.Scanner;

public class GestaoImobiliaria {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Imovel[] portfolio = new Imovel[2];

        System.out.println("Cadastrar Apartamento: ");
        System.out.print("Endereço: " );
        String endereco1 = input.nextLine();
        System.out.print("Área total: ");
        double areaTotal1 = input.nextDouble();
        input.nextLine();
        System.out.print("Valor base do aluguel: R$ ");
        double valorBaseAluguel1 = input.nextDouble();
        input.nextLine();
        System.out.print("Número do andar: ");
        int numeroAndar1 = input.nextInt();
        input.nextLine();
        System.out.print("Valor do condomínio: ");
        int valorCondominio1 = input.nextInt();
        input.nextLine();

        Apartamento apartamento = new Apartamento(endereco1, areaTotal1, valorBaseAluguel1, numeroAndar1, valorCondominio1);
        portfolio[0] = apartamento;

        System.out.println("===========================================");

        System.out.println("Cadastrar Casa: ");
        System.out.print("Endereço: " );
        String endereco2 = input.nextLine();
        System.out.print("Área total: ");
        double areaTotal2 = input.nextDouble();
        input.nextLine();
        System.out.print("Valor base do aluguel: R$ ");
        double valorBaseAluguel2 = input.nextDouble();
        input.nextLine();
        System.out.print("Tamanho do quintal: ");
        double tamanhoQuintal2 = input.nextDouble();
        input.nextLine();
        System.out.print("Possui piscina (true/false): ");
        boolean possuiPiscina2 = input.nextBoolean();
        input.nextLine();

        Casa casa = new Casa(endereco2, areaTotal2, valorBaseAluguel2, tamanhoQuintal2, possuiPiscina2);
        portfolio[1] = casa;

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
