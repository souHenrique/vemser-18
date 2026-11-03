package exercicio02.teste;

import exercicio02.dominio.Caminhao;
import exercicio02.dominio.Carro;
import exercicio02.dominio.Veiculo;

import java.util.Scanner;

public class GestaoFrota {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Veiculo[] frota = new Veiculo[2];
        int opcao = 0;

        for (int i = 0; i < frota.length; i++) {
            while (true) {
                System.out.print("Deseja cadastrar um Carro ou um Caminhão? [1 - Carro] / [2 - Caminhão]: ");
                opcao = input.nextInt();
                input.nextLine();
                if (opcao == 1 || opcao == 2) {
                    break;
                } else {
                    System.out.println("Opção inválida, tente novamente...");
                }
            }
            if (opcao == 1) {
                System.out.println("Preencha os dados do carro: ");
                System.out.print("Marca: ");
                String marca = input.nextLine();
                System.out.print("Modelo: ");
                String modelo = input.nextLine();
                System.out.print("Ano de fabricação: ");
                int anoFabricacao = input.nextInt();
                input.nextLine();
                System.out.print("Preço base: ");
                double precoBase = input.nextDouble();
                input.nextLine();
                System.out.print("Quantidade de portas: ");
                int quantidadePortas = input.nextInt();
                input.nextLine();
                System.out.print("Tem ar condicionado (true/false): ");
                boolean temArCondicionado = input.nextBoolean();
                input.nextLine();

                Carro carro = new Carro(marca, modelo, anoFabricacao, precoBase, quantidadePortas, temArCondicionado);
                frota[i] = carro;
            } else {
                System.out.println("Preencha os dados do caminhão: ");
                System.out.print("Marca: ");
                String marca = input.nextLine();
                System.out.print("Modelo: ");
                String modelo = input.nextLine();
                System.out.print("Ano de fabricação: ");
                int anoFabricacao = input.nextInt();
                input.nextLine();
                System.out.print("Preço base: ");
                double precoBase = input.nextDouble();
                input.nextLine();
                System.out.print("Capacidade de carga (toneladas): ");
                double capacidadeCargaToneladas = input.nextDouble();
                input.nextLine();
                System.out.print("Quantidade de eixos: ");
                int quantidadeEixos = input.nextInt();
                input.nextLine();

                Caminhao caminhao = new Caminhao(marca, modelo, anoFabricacao, precoBase, capacidadeCargaToneladas, quantidadeEixos);
                frota[i] = caminhao;
            }
            System.out.println("===============================================================");
        }

        for (Veiculo veiculo : frota) {
            veiculo.exibirDados();
            System.out.println("Preço final: R$ " + (veiculo.getPrecoBase() + veiculo.calcularImposto()));
            System.out.println("=======================================");
        }
    }
}
