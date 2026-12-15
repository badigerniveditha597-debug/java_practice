import java.util.Scanner;

public class CurvedSurfaceAreaOfCylinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius of the cylinder: ");
        double radius = sc.nextDouble();
        System.out.print("Enter the height of the cylinder: ");
        double height = sc.nextDouble();
        double curvedSurfaceArea = 2 * Math.PI * radius * height;
        System.out.println("The curved surface area of the cylinder is: " + curvedSurfaceArea);
        sc.close();
    }
}