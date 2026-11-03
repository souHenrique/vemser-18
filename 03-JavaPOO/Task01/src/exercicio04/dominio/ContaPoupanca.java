package exercicio04.dominio;

public class ContaPoupanca extends ContaBancaria {

    public ContaPoupanca(String titular, int numeroConta, double saldo) {
        super(titular, numeroConta, saldo);
    }

    @Override
    public void depositar(double valorDepositado) {
        setSaldo(super.getSaldo() + valorDepositado);
    }

    @Override
    public void sacar(double valorSacado) {
        if (super.getSaldo() < valorSacado) {
            System.out.println("Saldo insuficiente");
        } else {
            setSaldo(super.getSaldo() - valorSacado);
        }
    }

    public void renderRendimento(double taxa) {
        setSaldo(super.getSaldo() + (super.getSaldo() * (taxa / 100)));
    }
}
