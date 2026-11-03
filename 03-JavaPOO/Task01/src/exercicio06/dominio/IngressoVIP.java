package exercicio06.dominio;

public class IngressoVIP extends Ingresso {

    private double valorCamarote;
    private boolean temOpenBar;

    public IngressoVIP(String nomeEvento, double precoBase, double valorCamarote, boolean temOpenBar) {
        super(nomeEvento, precoBase);
        this.valorCamarote = valorCamarote;
        this.temOpenBar = temOpenBar;
    }

    @Override
    public double calcularPrecoFinal() {
        if (isTemOpenBar()) {
            return getPrecoBase() + getValorCamarote() + 100;
        } else {
            return getPrecoBase() + getValorCamarote();
        }
    }

    @Override
    public void exibirDados() {
        System.out.println("Nome do evento: " + getNomeEvento());
        System.out.println("Preço base R$ : " + getPrecoBase());
        System.out.println("Valor do camarote: R$ " + getValorCamarote());
        System.out.println("Possui open bar: " + isTemOpenBar());
    }

    public double getValorCamarote() {
        return valorCamarote;
    }

    public void setValorCamarote(double valorCamarote) {
        this.valorCamarote = valorCamarote;
    }

    public boolean isTemOpenBar() {
        return temOpenBar;
    }

    public void setTemOpenBar(boolean temOpenBar) {
        this.temOpenBar = temOpenBar;
    }
}
