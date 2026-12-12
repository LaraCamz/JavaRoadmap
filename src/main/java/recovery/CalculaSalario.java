package recovery;

import java.util.Scanner;

public class CalculaSalario {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            String nome;

            do {
                System.out.println("Nome do funcionario: ");
                nome = sc.nextLine();

                if (nome.isBlank()) {
                    System.out.println("Error: Preencha o campo nome.");
                }

            } while (nome.isBlank());

            double salarioBruto;

            do {
                System.out.println("Salário Bruto: ");
                salarioBruto = sc.nextDouble();
                if (salarioBruto < 0) {
                    System.out.println("Error: O salário não pode ser negativo.");
                }

            } while (salarioBruto < 0);

            double desconto;
            
            do {
                System.out.println("Desconto (%): ");
                desconto = sc.nextDouble();
                if (desconto < 0 || desconto > 100) {
                    System.out.println("Error: O desconto não pode ser menor que 0%, ou maior que 100%.");
                }
            } while (desconto < 0 || desconto > 100);

            double horaExtra;
            
            do {
                System.out.println("Horas extras: ");
                horaExtra = sc.nextDouble();
                if (horaExtra < 0) {
                    System.out.println("Error: A hora extra não pode ter quantidade negativa.");
                }
            } while (horaExtra < 0);

            double valorDaHoraExtra;
            
            do {
                System.out.println("Valor pago por hora extra: ");
                valorDaHoraExtra = sc.nextDouble();
                if (valorDaHoraExtra < 0) {
                    System.out.println("Error: O valor da hora extra não pode ser negativo.");
                }
            } while (valorDaHoraExtra < 0);

            double extras = valorDaHoraExtra * horaExtra;
            double valorDesconto = salarioBruto * (desconto / 100);
            double salarioLiquido = (salarioBruto + extras) - valorDesconto;

            System.out.println("----- RESUMO -----");
            System.out.println("Funcionario: " + nome);
            System.out.printf("Salário Bruto: R$ %.2f%n", salarioBruto);
            System.out.printf("Desconto: R$ %.2f%n", valorDesconto);
            System.out.printf("Horas extras: %.2f%n", horaExtra);
            System.out.printf("Extras: R$ %.2f%n", extras);
            System.out.printf("Salário Liquido: R$ %.2f%n", salarioLiquido);

        }
    }

}
