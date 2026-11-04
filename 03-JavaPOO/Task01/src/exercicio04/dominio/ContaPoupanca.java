package exercicio04.dominio;

public class ContaPoupanca extends ContaBancaria {

    public ContaPoupanca(String titular, int numeroConta, double saldo) {
        super(titular, numeroConta, saldo);
    }

    @Override
    public void sacar(double valorSacado) {
        if (super.getSaldo() < valorSacado) {
            System.out.println("Saldo insuficiente");
        } else {
            super.sacar(valorSacado);
        }
    }

    public void renderRendimento(double taxa) {
        super.depositar( super.getSaldo() * (taxa / 100));
    }
}
