import java.util.Scanner;
import java.util.Locale;

public class segunda3quest {
    public static void main(String[] args) {
        // Usa Locale.US para garantir que o ponto (.) funcione como separador decimal.
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Valor por hora (R$): ");
        double valorPorHora = scanner.nextDouble();

        System.out.print("Horas trabalhadas no mês: ");
        double horasTrabalhadas = scanner.nextDouble();

        // Cálculo
        double salario = valorPorHora * horasTrabalhadas;

        // Saída (usa printf para formatar com 2 casas decimais)
        System.out.printf("O salário total do mês é de R$%.2f\n", salario);

        scanner.close();
    }
}
