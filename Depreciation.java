import java.util.Scanner;

public class Depreciation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the initial value of the asset: ");
        double initialValue = scanner.nextDouble();
        System.out.print("Enter the annual depreciation rate (as a percentage): ");
        double depreciationRate = scanner.nextDouble();
        System.out.print("Enter the number of years: ");
        int years = scanner.nextInt();

        double finalValue = initialValue * Math.pow((1 - depreciationRate / 100), years);
        System.out.println("The value of the asset after " + years + " years is: " + finalValue);

        scanner.close();
    }
}