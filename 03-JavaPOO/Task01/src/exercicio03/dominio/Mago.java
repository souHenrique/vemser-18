package exercicio03.dominio;

public class Mago extends Personagem {

    private int mana;

    public Mago(String nome, int vida, int nivel, int mana) {
        super(nome, vida, nivel);
        this.mana = mana;
    }

    @Override
    public void receberDano(int dano) {
        int vidaRestante =  getVida() - dano;
        setVida(vidaRestante);
    }

    @Override
    public int atacar(int dano) {
        if (getMana() <= 0) {
            return dano / 2;
        } else {
            setMana(getMana() - 20);
            return dano;
        }
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }
}
