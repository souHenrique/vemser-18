package exercicio01.dominio;

public class ProdutoPromocional extends Produto {

    private double desconto;

    public ProdutoPromocional(String nome, double precoBase, double desconto) {
        super(nome, precoBase);
        this.desconto = desconto;
    }

    @Override
    public double calcularPrecoFinal() {
        return getPrecoBase() - (getPrecoBase() * (this.desconto / 100));
    }

    public double getDesconto() {
        return desconto;
    }

    public void setDesconto(double desconto) {
        this.desconto = desconto;
    }
}
