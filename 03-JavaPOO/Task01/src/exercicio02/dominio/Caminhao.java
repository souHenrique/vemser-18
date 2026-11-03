package exercicio02.dominio;

public class Caminhao extends Veiculo {

    private double capacidadeCargaToneladas;
    private int quantidadeEixo;

    public Caminhao(String marca, String modelo, int anoFabricacao, double precoBase, double capacidadeCargaToneladas, int quantidadeEixo) {
        super(marca, modelo, anoFabricacao, precoBase);
        this.capacidadeCargaToneladas = capacidadeCargaToneladas;
        this.quantidadeEixo = quantidadeEixo;
    }

    @Override
    public double calcularImposto() {
        return (getCapacidadeCargaToneladas() * getQuantidadeEixo()) * 10;
    }

    @Override
    public void exibirDados() {
        System.out.println("Caminhão: ");
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Ano de fabricação: " + getAnoFabricacao());
        System.out.println("Preço base: " + getPrecoBase());
        System.out.println("Capacidade de carga (toneladas): " + getCapacidadeCargaToneladas());
        System.out.println("Quantidade de eixos: " + getQuantidadeEixo());
        System.out.println("Valor do imposto: R$ " + calcularImposto());
    }

    public double getCapacidadeCargaToneladas() {
        return capacidadeCargaToneladas;
    }

    public void setCapacidadeCargaToneladas(double capacidadeCargaToneladas) {
        this.capacidadeCargaToneladas = capacidadeCargaToneladas;
    }

    public int getQuantidadeEixo() {
        return quantidadeEixo;
    }

    public void setQuantidadeEixo(int quantidadeEixo) {
        this.quantidadeEixo = quantidadeEixo;
    }
}
