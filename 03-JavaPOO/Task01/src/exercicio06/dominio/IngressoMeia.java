package exercicio06.dominio;

public class IngressoMeia extends Ingresso {
    private String documentoComprobatorio;
    private double percentualDesconto;

    public IngressoMeia(String nomeEvento, double precoBase, String documentoComprobatorio, double percentualDesconto) {
        super(nomeEvento, precoBase);
        this.documentoComprobatorio = documentoComprobatorio;
        this.percentualDesconto = percentualDesconto;
    }

    @Override
    public double calcularPrecoFinal() {
        return getPrecoBase() - (getPrecoBase() * getPercentualDesconto());
    }

    @Override
    public void exibirDados() {
        System.out.println("Nome do evento: " + getNomeEvento());
        System.out.println("Preço base R$ : " + getPrecoBase());
        System.out.println("Documento comprobatório: " + getDocumentoComprobatorio());
        System.out.println("Percentual de desconto: " + getPercentualDesconto());
    }

    public String getDocumentoComprobatorio() {
        return documentoComprobatorio;
    }

    public void setDocumentoComprobatorio(String documentoComprobatorio) {
        this.documentoComprobatorio = documentoComprobatorio;
    }

    public double getPercentualDesconto() {
        return percentualDesconto;
    }

    public void setPercentualDesconto(double percentualDesconto) {
        this.percentualDesconto = percentualDesconto;
    }
}
