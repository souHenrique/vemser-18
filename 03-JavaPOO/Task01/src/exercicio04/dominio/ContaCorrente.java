package exercicio04.dominio;

public class ContaCorrente extends ContaBancaria {
    private double limiteSaqueADescoberto;

    public ContaCorrente(String titular, int numeroConta, double saldo, double limiteSaqueADescoberto) {
        super(titular, numeroConta, saldo);
        this.limiteSaqueADescoberto = limiteSaqueADescoberto;
    }

    @Override
    public void depositar(double valorDepositado) {
        setSaldo(super.getSaldo() + valorDepositado);
    }

    @Override
    public void sacar(double valorSacado) {
        if (super.getSaldo() - valorSacado >= -limiteSaqueADescoberto) {
            setSaldo(super.getSaldo() - valorSacado);
        } else {
            System.out.println("Saldo insuficiente");
        }
    }

    public double getLimiteSaqueADescoberto() {
        return limiteSaqueADescoberto;
    }

    public void setLimiteSaqueADescoberto(double limiteSaqueADescoberto) {
        this.limiteSaqueADescoberto = limiteSaqueADescoberto;
    }
}
