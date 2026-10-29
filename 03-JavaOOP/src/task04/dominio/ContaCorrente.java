package task04.dominio;

public class ContaCorrente extends ContaBancaria {
    private double limiteSaqueADescoberto;

    public ContaCorrente(String titular, int numeroConta, double saldo, double limiteSaqueADescoberto) {
        super(titular, numeroConta, saldo);
        this.limiteSaqueADescoberto = limiteSaqueADescoberto;
    }

    @Override
    public double depositar(double valorDepositado) {
        return super.depositar(valorDepositado);
    }

    @Override
    public double sacar(double valorSacado) {
        return (super.getSaldo() + limiteSaqueADescoberto) - valorSacado;
    }

    public double getLimiteSaqueADescoberto() {
        return limiteSaqueADescoberto;
    }

    public void setLimiteSaqueADescoberto(double limiteSaqueADescoberto) {
        this.limiteSaqueADescoberto = limiteSaqueADescoberto;
    }
}
