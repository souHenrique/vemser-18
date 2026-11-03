package exercicio06.dominio;

public class Ingresso {
    private String nomeEvento;
    private double precoBase;

    public Ingresso(String nomeEvento, double precoBase) {
        this.nomeEvento = nomeEvento;
        this.precoBase = precoBase;
    }

    public double calcularPrecoFinal() {
        return getPrecoBase();
    }

    public void exibirDados() {
        System.out.println("Nome do evento: " + getNomeEvento());
        System.out.println("Preço base R$ : " + getPrecoBase());
    }

    public String getNomeEvento() {
        return nomeEvento;
    }

    public void setNomeEvento(String nomeEvento) {
        this.nomeEvento = nomeEvento;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        this.precoBase = precoBase;
    }
}
