import java.util.Scanner;
public class AreaOfRectangle {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the length of the rectangle:");
        double l = sc.nextDouble();
        System.out.println("enter the width of the rectangle");
        double w = sc.nextDouble();
        double area = l * w;
        System.out.println("the area of the rectangle is: " + area);
        sc.close();
    }
}