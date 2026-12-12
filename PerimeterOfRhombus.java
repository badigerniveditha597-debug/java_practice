import java.util.Scanner;
public class PerimeterOfRhombus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the side of the rhombus: ");
        double side = sc.nextDouble();
        double perimeter = 4 * side;
        System.out.println("The perimeter of the rhombus is: " + perimeter);
        sc.close();
    }
    
}
