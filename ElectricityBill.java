import java.util.Scanner;
public class ElectricityBill {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of units consumed: ");
        int units = scanner.nextInt();
        double billAmount = 0;
        if (units <= 100) {
            billAmount = units * 1.5;
        } else if (units <= 200) {
            billAmount = 100 * 1.5 + (units - 100) * 2.5;
        } else {
            billAmount = 100 * 1.5 + 100 * 2.5 + (units - 200) * 4.5;
        }
        System.out.println("The electricity bill amount is: " + billAmount);
    }
}
