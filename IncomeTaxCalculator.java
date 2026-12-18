import java.util.Scanner;

public class IncomeTaxCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Annual Taxable Income: Rs ");
        double income = sc.nextDouble();

        double baseTax = 0.0;
        if (income > 1_200_000) {
            baseTax += (income - 1_200_000) * 0.15;
            baseTax += 500_000 * 0.10; // 7L to 12L
            baseTax += 400_000 * 0.05; // 3L to 7L
        } else if (income > 700_000) {
            baseTax += (income - 700_000) * 0.10;
            baseTax += 400_000 * 0.05;
        } else if (income > 300_000) {
            baseTax += (income - 300_000) * 0.05;
        }

        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double netTakeHome = income - totalTax;

        System.out.printf("Base Tax       : Rs %.2f%n", baseTax);
        System.out.printf("Cess (4%%)      : Rs %.2f%n", cess);
        System.out.printf("Total Tax      : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home  : Rs %.2f%n", netTakeHome);
        sc.close();
    }
}