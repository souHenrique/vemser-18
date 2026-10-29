package task04.dominio;

public class ContaPoupanca extends ContaBancaria {

    public ContaPoupanca(String titular, int numeroConta, double saldo) {
        super(titular, numeroConta, saldo);
    }

    @Override
    public double depositar(double valorDepositado) {
        return super.depositar(valorDepositado);
    }

    @Override
    public double sacar(double valorSacado) {
        if (super.getSaldo() < valorSacado) {
            return 0;
        } else {
            return super.sacar(valorSacado);
        }
    }

    public double renderRendimento(double taxa) {
        return super.getSaldo() + (super.getSaldo() * taxa);
    }
}
