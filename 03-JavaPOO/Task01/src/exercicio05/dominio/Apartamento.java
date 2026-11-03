package exercicio05.dominio;

public class Apartamento extends Imovel {

    private int numeroAndar;
    private double valorCondominio;

    public Apartamento(String endereco, double areaTotal, double valorBaseAluguel, int numeroAndar, double valorCondominio) {
        super(endereco, areaTotal, valorBaseAluguel);
        this.numeroAndar = numeroAndar;
        this.valorCondominio = valorCondominio;
    }

    @Override
    public double calcularValorTotalLocacao() {
        return getValorBaseAluguel() + getValorCondominio();
    }

    @Override
    public void exibirDados() {
        System.out.println("Apartamento: ");
        System.out.println("Endereco: " + getEndereco());
        System.out.println("Área total: " + getAreaTotal());
        System.out.println("Valor base de aluguel: R$ " + getValorBaseAluguel());
        System.out.println("Número do andar: " + getNumeroAndar());
        System.out.println("Valor do condomínio: R$ " + getValorCondominio());
    }

    public int getNumeroAndar() {
        return numeroAndar;
    }

    public void setNumeroAndar(int numeroAndar) {
        this.numeroAndar = numeroAndar;
    }

    public double getValorCondominio() {
        return valorCondominio;
    }

    public void setValorCondominio(double valorCondominio) {
        this.valorCondominio = valorCondominio;
    }
}
