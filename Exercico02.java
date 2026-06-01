import java.util.Scanner;

public class Exercico02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o valor consumido em m³: ");
        double volumeM3 = sc.nextDouble();
        System.out.println("Informe o valor do m³ R$: ");
        double valorM3 = sc.nextDouble();
        System.out.println("Informe o valor da tarifa fixa R$: ");
        double tarifaFixa = sc.nextDouble();
        System.out.println("Informe o valor percentual do esgoto: ");
        double percentualEsgoto = sc.nextDouble();

        double custoAgua = volumeM3 * valorM3;
        double subtotal = custoAgua + tarifaFixa;
        double valorEsgoto = subtotal * (percentualEsgoto / 100.0);
        double valorTotal = subtotal + valorEsgoto;

        System.out.printf("Subtotal: R$ %.2f\n", subtotal);
        System.out.printf("Total a pagar: R$ %.2f", valorTotal);

        sc.close();
    }
}
