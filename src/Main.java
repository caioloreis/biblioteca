import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double multaPorDia = 1.50;

        // Leitura dos dias de atraso
        int diasAtraso;
        System.out.println("Digite os dias de atraso");
        diasAtraso = sc.nextInt();

        System.out.println("Você digitou: " + diasAtraso + " dia(s) de atraso");

        // Validação: dias negativos não fazem sentido
        if (diasAtraso < 0) {
            System.out.println("Aviso: os dias de atraso não podem ser negativos.");
            sc.close();
            return;
        }

        // Leitura da quantidade de empréstimos ativos
        int emprestimosAtivos;
        System.out.println("Digite a quantidade de empréstimos ativos");
        emprestimosAtivos = sc.nextInt();

        // Verificação do limite de 3 empréstimos
        if (emprestimosAtivos >= 3) {
            System.out.println("Limite de 3 empréstimos atingido. Devolva um livro antes de pegar outro.");
        } else {
            System.out.println("Empréstimo permitido. Você possui " + emprestimosAtivos + " empréstimo(s) ativo(s).");
        }

        // Cálculo da multa (dias de atraso x valor por dia)
        double multaTotal = diasAtraso * multaPorDia;
        System.out.printf("Multa total: R$ %.2f%n", multaTotal);

        // Multa acumulada dia a dia
        for (int dia = 1; dia <= diasAtraso; dia++) {
            double multaDoDia = dia * multaPorDia;
            System.out.printf("Dia %d: R$ %.2f%n", dia, multaDoDia);
        }

        sc.close();
    }
}
