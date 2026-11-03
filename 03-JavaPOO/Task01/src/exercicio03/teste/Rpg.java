package exercicio03.teste;

import exercicio03.dominio.Arqueiro;
import exercicio03.dominio.Guerreiro;
import exercicio03.dominio.Mago;

public class Rpg {
    public static void main(String[] args) {
        Guerreiro guerreiro = new Guerreiro("Aragorn", 900, 100, 90, 50);
        Mago mago = new Mago("Gandalf", 600, 100, 400);
        Arqueiro arqueiro = new Arqueiro("Legolas", 400, 100, 90);

        System.out.println(" --- BATALHA --- ");

        System.out.println("Guerreiro vs Mago");
        System.out.println("Mago atacou o guerreiro");
        guerreiro.receberDano(mago.atacar(100));
        System.out.printf("Mago ficou com %d de mana restante\n", mago.getMana());
        System.out.printf("Guerreiro ficou com %d de vida restante\n", guerreiro.getVida());

        System.out.println("------------------------------------------");

        System.out.println("Mago atacou o guerreiro");
        guerreiro.receberDano(mago.atacar(40));
        System.out.printf("Mago ficou com %d de mana restante\n", mago.getMana());
        System.out.printf("Guerreiro ficou com %d de vida restante\n", guerreiro.getVida());

        System.out.println("------------------------------------------");

        System.out.println("Arqueiro atacou o guerreiro");
        guerreiro.receberDano(arqueiro.atacar(150));
        System.out.printf("Arqueiro causou %d de dano com o crítico\n", arqueiro.atacar(150));
        System.out.printf("Guerreiro ficou com %d de vida restante\n", guerreiro.getVida());

        System.out.println("------------------------------------------");

        System.out.println("Arqueiro atacou o guerreiro");
        guerreiro.receberDano(arqueiro.atacar(50));
        System.out.printf("Arqueiro causou %d de dano com o crítico\n", arqueiro.atacar(50));
        System.out.printf("Guerreiro ficou com %d de vida restante\n", guerreiro.getVida());
    }
}
