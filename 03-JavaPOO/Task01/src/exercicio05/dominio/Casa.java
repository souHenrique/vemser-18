package exercicio05.dominio;

public class Casa extends Imovel {

    private double tamanhoQuintal;
    private boolean possuiPiscina;

    public Casa(String endereco, double areaTotal, double valorBaseAluguel, double tamanhoQuintal, boolean possuiPiscina) {
        super(endereco, areaTotal, valorBaseAluguel);
        this.tamanhoQuintal = tamanhoQuintal;
        this.possuiPiscina = possuiPiscina;
    }

    @Override
    public double calcularValorTotalLocacao() {
        if (possuiPiscina) {
            return getValorBaseAluguel() + (getValorBaseAluguel() * 0.3);
        } else {
            return getValorBaseAluguel();
        }
    }

    @Override
    public void exibirDados() {
        System.out.println("Casa: ");
        System.out.println("Endereco: " + getEndereco());
        System.out.println("Área total: " + getAreaTotal());
        System.out.println("Valor base de aluguel: R$ " + getValorBaseAluguel());
        System.out.println("Tamanho do quintal: " + getTamanhoQuintal());
        System.out.println("Possui piscina: " + isPossuiPiscina());
    }

    public double getTamanhoQuintal() {
        return tamanhoQuintal;
    }

    public void setTamanhoQuintal(double tamanhoQuintal) {
        this.tamanhoQuintal = tamanhoQuintal;
    }

    public boolean isPossuiPiscina() {
        return possuiPiscina;
    }

    public void setPossuiPiscina(boolean possuiPiscina) {
        this.possuiPiscina = possuiPiscina;
    }
}
