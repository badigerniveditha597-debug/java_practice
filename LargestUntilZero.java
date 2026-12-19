import java.util.Scanner;
public class LargestUntilZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int largest = Integer.MIN_VALUE;
        int number;

        System.out.println("Enter numbers to find the largest (enter 0 to stop):");
        while (true) {
            number = sc.nextInt();
            if (number == 0) {
                break;
            }
            if (number > largest) {
                largest = number;
            }
        }

        if (largest == Integer.MIN_VALUE) {
            System.out.println("No numbers were entered.");
        } else {
            System.out.println("The largest number is: " + largest);
        }
        sc.close();
    }
}
