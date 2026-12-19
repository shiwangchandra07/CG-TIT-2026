import java.util.Scanner; // 1. Import the Scanner class

public class LoanScreener {
    public static void main(String[] args) {
        // 2. Create a Scanner object to read keyboard input
        Scanner sc = new Scanner(System.in);

        // 3. Ask the user for values and store them
        System.out.print("Enter Credit Score (0-900): ");
        int creditScore = sc.nextInt();

        System.out.print("Enter Annual Income (in Rs): ");
        double annualIncome = sc.nextDouble();

        System.out.print("Enter Debt Ratio (%): ");
        double debtRatio = sc.nextDouble();

        String decision;

        // Same priority screening rules as before
        if (creditScore < 600) {
            decision = "Rejected";
        } else if (creditScore >= 750 && debtRatio <= 40) {
            decision = "Approved (Prime 9.0%)";
        } else if (creditScore >= 600 && creditScore <= 749 && debtRatio <= 35 && annualIncome >= 400000) {
            decision = "Approved (Standard 11.5%)";
        } else {
            decision = "Manual Review";
        }

        // Print the final result
        System.out.println("Loan Decision: " + decision);

        sc.close(); // 4. Close the Scanner when done
    }
}