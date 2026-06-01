// Estruturas Imperetivas 

import java.util.Scanner;

public class Exercicio-estruturas-imperativas{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a quantidade de horas que você trabalha no mês: ");
        double horaTrabalhadanoMes = sc.nextDouble();
        System.out.println("Informe o valor da hora de trabalho: ");
        double valorHoraTrabalho = sc.nextDouble();

        double valorBruto = horaTrabalhadanoMes * valorHoraTrabalho;

        System.out.printf("Salário bruto: %.2f", valorBruto);

        sc.close();
    }

}
