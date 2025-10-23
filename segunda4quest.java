import java.util.Scanner;

public class segunda4quest {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Quanto você ganha por hora? R$ ");
        double valorHora = s.nextDouble();

        System.out.print("Quantas horas você trabalhou no mês? ");
        double horas = s.nextDouble();

        double salarioBruto = valorHora * horas;
        double descontoIR = salarioBruto * 0.11;     // 11% Imposto de Renda
        double descontoINSS = salarioBruto * 0.08;   // 8% INSS
        double descontoSindicato = salarioBruto * 0.05; // 5% Sindicato

        double salarioLiquido = salarioBruto - descontoIR - descontoINSS - descontoSindicato;

        System.out.printf("Salário bruto: R$ %.2f%n", salarioBruto);
        System.out.printf("Quanto pagou ao INSS: R$ %.2f%n", descontoINSS);
        System.out.printf("Quanto pagou ao sindicato: R$ %.2f%n", descontoSindicato);
        System.out.printf("Salário líquido: R$ %.2f%n", salarioLiquido);

        s.close();
    }
}
