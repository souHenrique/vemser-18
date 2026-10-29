package task03.teste;

import task03.dominio.Arqueiro;
import task03.dominio.Guerreiro;
import task03.dominio.Mago;

public class Rpg {
    public static void main(String[] args) {
        Guerreiro guerreiro = new Guerreiro("Aragorn", 900, 100, 90, 50);
        Mago mago = new Mago("Gandalf", 600, 100, 400);
        Arqueiro arqueiro = new Arqueiro("Legolas", 400, 100, 90);
    }
}
