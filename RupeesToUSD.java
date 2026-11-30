import java.util.Scanner;

public class RupeesToUSD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount in Rupees: ");
        double rupees = sc.nextDouble();
        double usd = rupees / 82.0; // Assuming 1 USD = 82 Rupees
        System.out.printf("Equivalent amount in USD: %.2f%n", usd);
        sc.close();
    }
}
