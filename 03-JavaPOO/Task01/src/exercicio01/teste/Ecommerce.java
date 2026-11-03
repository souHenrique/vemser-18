package exercicio01.teste;

import exercicio01.dominio.Produto;
import exercicio01.dominio.ProdutoDigital;
import exercicio01.dominio.ProdutoFisico;
import exercicio01.dominio.ProdutoPromocional;

public class Ecommerce {
    public static void main(String[] args) {
        Produto monitor = new Produto("Monitor", 900);
        ProdutoFisico notebook = new ProdutoFisico("Notebook Lenovo", 3999, 5, 10);
        ProdutoDigital pacoteOffice = new ProdutoDigital("Pacote Office Microsoft", 899, 50);
        ProdutoPromocional mouse = new ProdutoPromocional("Mouse Logitech", 299, 30);

        System.out.println(" --- Valores atualizados ---");
        System.out.println("Produto: " + monitor.getNome());
        System.out.println("Valor: R$ " + monitor.calcularPrecoFinal());
        System.out.println("-------------------------------------------");
        System.out.println("Produto: " + notebook.getNome());
        System.out.println("Valor: R$ " + notebook.calcularPrecoFinal());
        System.out.println("-------------------------------------------");
        System.out.println("Produto: " + pacoteOffice.getNome());
        System.out.println("Valor: R$ " + pacoteOffice.calcularPrecoFinal());
        System.out.println("-------------------------------------------");
        System.out.println("Produto: " + mouse.getNome());
        System.out.println("Valor: R$ " + mouse.calcularPrecoFinal());
        System.out.println("-------------------------------------------");
    }
}
