import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o valor da sua compra em dólar (USD): ");
        double dolar = sc.nextDouble();
        System.out.println("Informe a cotação oficial atual do dólar: ");
        double cotacaoOficial = sc.nextDouble();
        System.out.println("Informe o percentual do SPREAD: ");
        double spread = sc.nextDouble();

        double valorSpread = cotacaoOficial * (spread / 100.0);
        double cotacaoFinal = cotacaoOficial + valorSpread;
        double totalBrl = dolar * cotacaoFinal;

        System.out.printf("Cotação aplicada: R$ %.2f\n", cotacaoFinal);
        System.out.printf("Total BRL: R$ %.2f\n", totalBrl);

        sc.close();
    }

}
