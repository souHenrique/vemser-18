package task03.dominio;

public class Arqueiro extends Personagem {

    private double chanceCritico;

    public Arqueiro(String nome, int vida, int nivel, double chanceCritico) {
        super(nome, vida, nivel);
        this.chanceCritico = chanceCritico;
    }

    @Override
    public void receberDano(int dano) {
        super.receberDano(dano);
    }

    @Override
    public void atacar(int dano) {
        if (chanceCritico > 80) {
            super.atacar(dano + 100);
        } else {
            super.atacar(dano);
        }
    }

    public double getChanceCritico() {
        return chanceCritico;
    }

    public void setChanceCritico(double chanceCritico) {
        this.chanceCritico = chanceCritico;
    }
}
