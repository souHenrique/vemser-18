package exercicio02.dominio;

public class Carro extends Veiculo {

    private int quantidadePortas;
    private boolean temArCondicionado;

    public Carro(String marca, String modelo, int anoFabricacao, double precoBase, int quantidadePortas, boolean temArCondicionado) {
        super(marca, modelo, anoFabricacao, precoBase);
        this.quantidadePortas = quantidadePortas;
        this.temArCondicionado = temArCondicionado;
    }

    @Override
    public double calcularImposto() {
        double imposto = 0;
        if (quantidadePortas <= 2) {
            imposto += (getPrecoBase() * 0.05);
        } else if (quantidadePortas <= 4){
            imposto += (getPrecoBase() * 0.1);
        } else {
            imposto += (getPrecoBase() * 0.2);
        }

        if (temArCondicionado) {
            imposto += (getPrecoBase() * 0.2);
        }

        return imposto;
    }

    @Override
    public void exibirDados() {
        System.out.println("Carro: ");
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Ano de fabricação: " + getAnoFabricacao());
        System.out.println("Preço base: " + getPrecoBase());
        System.out.println("Quantidade de portas: " + getQuantidadePortas());
        System.out.println("Tem ar condicionado: " + isTemArCondicionado());
        System.out.println("Valor do imposto: R$ " + calcularImposto());
    }

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(int quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
    }

    public boolean isTemArCondicionado() {
        return temArCondicionado;
    }

    public void setTemArCondicionado(boolean temArCondicionado) {
        this.temArCondicionado = temArCondicionado;
    }
}
