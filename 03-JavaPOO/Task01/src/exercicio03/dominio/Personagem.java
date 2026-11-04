package exercicio03.dominio;

public class Personagem {

    private String nome;
    private int vida;
    private int nivel;

    public Personagem(String nome, int vida, int nivel) {
        this.nome = nome;
        this.vida = vida;
        this.nivel = nivel;
    }

    public void receberDano(int dano) {
        int vidaRestante =  getVida() - dano;
        setVida(vidaRestante);

        if (getVida() <= 0) {
            setVida(0);
            System.out.println(getNome() + " morreu!");
        }
    }

    public int atacar(int dano) {
        return dano;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }
}
