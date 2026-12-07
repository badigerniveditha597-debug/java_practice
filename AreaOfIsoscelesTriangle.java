import java.util.Scanner;
public class AreaOfIsoscelesTriangle {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the base of the triangle:");
        double b = sc.nextDouble();
        System.out.println("enter the height of the triangle");
        double h = sc.nextDouble();
        double area = 0.5 * b * h;
        System.out.println("the area of the triangle is: " + area);
        sc.close();
    }
    
}
