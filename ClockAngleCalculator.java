import java.util.Scanner;

public class ClockAngleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Time (H:MM): ");
        String input = sc.next().trim();
        String[] parts = input.split(":");

        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        double hourAngle = (hour % 12) * 30.0 + minute * 0.5;
        double minuteAngle = minute * 6.0;

        double diff = Math.abs(hourAngle - minuteAngle);
        double smallerAngle = Math.min(diff, 360.0 - diff);

        System.out.printf("Smaller Hand Angle at %s -> %.1f degrees%n", input, smallerAngle);
        sc.close();
    }
}