package exercicio03.dominio;

public class Guerreiro extends Personagem {

    private int armaduraExtra;
    private int porcentagemDanoAbsorvido;

    public Guerreiro(String nome, int vida, int nivel, int armaduraExtra, int porcentagemDanoAbsorvido) {
        super(nome, vida, nivel);
        this.armaduraExtra = armaduraExtra;
        this.porcentagemDanoAbsorvido = porcentagemDanoAbsorvido;
    }

    @Override
    public void receberDano(int dano) {
        if (dano > getArmaduraExtra()) {
            int vidaRestante =  getVida() - dano;
            setVida(vidaRestante);
        } else {
            int danoAbsorvido = (dano * porcentagemDanoAbsorvido) / 100;
            int danoRecebido = dano - danoAbsorvido;
            int vidaRestante =  getVida() - danoRecebido;
            setVida(vidaRestante);
        }
    }

    @Override
    public int atacar(int dano) {
        return dano;
    }

    public int getArmaduraExtra() {
        return armaduraExtra;
    }

    public void setArmaduraExtra(int armaduraExtra) {
        this.armaduraExtra = armaduraExtra;
    }

    public int getPorcentagemDanoAbsorvido() {
        return porcentagemDanoAbsorvido;
    }

    public void setPorcentagemDanoAbsorvido(int porcentagemDanoAbsorvido) {
        this.porcentagemDanoAbsorvido = porcentagemDanoAbsorvido;
    }
}
