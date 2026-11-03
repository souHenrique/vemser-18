package exercicio02.teste;

import exercicio02.dominio.Caminhao;
import exercicio02.dominio.Carro;
import exercicio02.dominio.Veiculo;

import java.util.Scanner;

public class GestaoFrota {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Veiculo[] frota = new Veiculo[2];

        System.out.println("Preencha os dados do carro: ");
        System.out.print("Marca: ");
        String marca1 = input.nextLine();
        System.out.print("Modelo: ");
        String modelo1 = input.nextLine();
        System.out.print("Ano de fabricação: ");
        int anoFabricacao1 = input.nextInt();
        input.nextLine();
        System.out.print("Preço base: ");
        double precoBase1 = input.nextDouble();
        input.nextLine();
        System.out.print("Quantidade de portas: ");
        int quantidadePortas1 = input.nextInt();
        input.nextLine();
        System.out.print("Tem ar condicionado (true/false): ");
        boolean temArCondicionado1 = input.nextBoolean();
        input.nextLine();
        System.out.println("======================================");

        Carro carro1 = new Carro(marca1, modelo1, anoFabricacao1, precoBase1, quantidadePortas1, temArCondicionado1);
        frota[0] = carro1;

        System.out.println("Preencha os dados do caminhão: ");
        System.out.print("Marca: ");
        String marca2 = input.nextLine();
        System.out.print("Modelo: ");
        String modelo2 = input.nextLine();
        System.out.print("Ano de fabricação: ");
        int anoFabricacao2 = input.nextInt();
        input.nextLine();
        System.out.print("Preço base: ");
        double precoBase2 = input.nextDouble();
        input.nextLine();
        System.out.print("Capacidade de carga (toneladas): ");
        double capacidadeCargaToneladas = input.nextDouble();
        input.nextLine();
        System.out.print("Quantidade de eixos: ");
        int quantidadeEixos = input.nextInt();
        input.nextLine();

        Caminhao caminhao1 = new Caminhao(marca2, modelo2, anoFabricacao2, precoBase2, capacidadeCargaToneladas, quantidadeEixos);
        frota[1] = caminhao1;

        for (Veiculo veiculo : frota) {
            veiculo.exibirDados();
            System.out.println("Preço final: R$ " + veiculo.calcularImposto());
            System.out.println("==================================");
        }
    }
}
