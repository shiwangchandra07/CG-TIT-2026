import java.util.Scanner;

public class FreightTariffCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Zone (N/S/E/W): ");
        char zone = Character.toUpperCase(sc.next().charAt(0));

        System.out.print("Weight (kg): ");
        double weight = sc.nextDouble();

        System.out.print("Hazardous (Yes/No): ");
        boolean isHazardous = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Priority (Yes/No): ");
        boolean isPriority = sc.next().equalsIgnoreCase("Yes");

        double ratePerKg = switch (zone) {
            case 'N' -> 12.0;
            case 'S' -> 15.0;
            case 'E' -> 18.0;
            case 'W' -> 14.0;
            default -> throw new IllegalArgumentException("Invalid zone: " + zone);
        };

        double zoneBaseCharge = weight * ratePerKg;
        double heavyFee = (weight > 50) ? zoneBaseCharge * 0.10 : 0.0;
        double hazardFee = isHazardous ? 500.0 : 0.0;

        double total = zoneBaseCharge + heavyFee + hazardFee;
        if (isPriority) {
            total *= 1.25;
        }

        System.out.printf("Zone Base Charge  : Rs %.2f%n", zoneBaseCharge);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);
        sc.close();
    }
}