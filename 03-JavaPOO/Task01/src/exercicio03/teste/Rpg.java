package exercicio03.teste;

import exercicio03.dominio.Arqueiro;
import exercicio03.dominio.Guerreiro;
import exercicio03.dominio.Mago;
import exercicio03.dominio.Personagem;

import java.util.Scanner;

public class Rpg {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int opcaoJogador;
        int opcaoInimigo;
        Personagem jogador;
        Personagem inimigo;

        Guerreiro guerreiro = new Guerreiro("Aragorn", 900, 100, 90, 50);
        Mago mago = new Mago("Gandalf", 600, 100, 400);
        Arqueiro arqueiro = new Arqueiro("Legolas", 400, 100, 90);

        while (true) {
            System.out.println(" --- BATALHA --- ");

            System.out.println("Seu personagem: \n" +
                    "1 - Guerreiro;\n" +
                    "2 - Mago;\n" +
                    "3 - Arqueiro;\n" +
                    "Selecione o seu personagem: ");
            opcaoJogador = input.nextInt();
            input.nextLine();
            if (opcaoJogador == 1 || opcaoJogador == 2 || opcaoJogador == 3) {
                System.out.println("Seu inimigo: \n" +
                        "1 - Guerreiro;\n" +
                        "2 - Mago;\n" +
                        "3 - Arqueiro;\n" +
                        "Selecione o seu inimigo: ");
                opcaoInimigo = input.nextInt();
                input.nextLine();
                if (opcaoInimigo == 1 || opcaoInimigo == 2 || opcaoInimigo == 3) {
                    break;
                } else {
                    System.out.println("Opção inválida");
                }
            } else {
                System.out.println("Opção inválida");
            }
        }

        jogador = switch (opcaoJogador) {
            case 1 -> guerreiro;
            case 2 -> mago;
            case 3 -> arqueiro;
            default -> null;
        };

        inimigo = switch (opcaoInimigo) {
            case 1 -> guerreiro;
            case 2 -> mago;
            case 3 -> arqueiro;
            default -> null;
        };


        System.out.println(" --- " + jogador.getNome() + " vs " + inimigo.getNome() + " --- ");

        while (jogador.getVida() > 0 && inimigo.getVida() > 0) {
            int danoJogador = jogador.atacar((int) (Math.random() * 101));
            System.out.printf("%s atacou causando %d de dano!\n", jogador.getNome(), danoJogador);
            inimigo.receberDano(danoJogador);
            System.out.printf("Vida restante de %s: %d\n", inimigo.getNome(), inimigo.getVida());
            if (inimigo.getVida() <= 0) {
                System.out.println("\nVitória de " + jogador.getNome() + "!");
                break;
            }

            System.out.println("======================================================");

            int danoInimigo = inimigo.atacar((int) (Math.random() * 101));
            System.out.printf("%s atacou causando %d de dano!\n", inimigo.getNome(), danoInimigo);
            jogador.receberDano(danoInimigo);
            System.out.printf("Vida restante de %s: %d\n", jogador.getNome(), jogador.getVida());
            if (jogador.getVida() <= 0) {
                System.out.println("\nVitória de " + inimigo.getNome() + "!");
                break;
            }
        }
    }
}
