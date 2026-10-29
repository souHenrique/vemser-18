package task03.dominio;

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
        this.vida -= dano;
        if (getVida() < 0) {
            System.out.println("Você morreu!");
        }
    }

    public void atacar(int dano) {
        System.out.println("Dano causado: " + dano);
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
