import java.util.Scanner;
public class TotalSurfaceAreaOfCube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the side length of the cube: ");
        double side = sc.nextDouble();
        double totalSurfaceArea = 6 * side * side;
        System.out.println("The total surface area of the cube is: " + totalSurfaceArea);
        sc.close();
    }
}
