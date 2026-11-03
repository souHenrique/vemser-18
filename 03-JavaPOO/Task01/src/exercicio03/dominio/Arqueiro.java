package exercicio03.dominio;

public class Arqueiro extends Personagem {

    private double chanceCritico;

    public Arqueiro(String nome, int vida, int nivel, double chanceCritico) {
        super(nome, vida, nivel);
        this.chanceCritico = chanceCritico;
    }

    @Override
    public void receberDano(int dano) {
        int vidaRestante =  getVida() - dano;
        setVida(vidaRestante);
    }

    @Override
    public int atacar(int dano) {
        if (chanceCritico > 80) {
            return dano + 100;
        } else {
            return dano;
        }
    }

    public double getChanceCritico() {
        return chanceCritico;
    }

    public void setChanceCritico(double chanceCritico) {
        this.chanceCritico = chanceCritico;
    }
}
