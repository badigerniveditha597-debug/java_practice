import java.util.Scanner;
public class AreaOfRhombus {
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the diagonal1 of the rhombus:");
    double d1 = sc.nextDouble();
    System.out.println("enter the diagonal2 of the rhombus:");
    double d2 = sc.nextDouble();
    double area = 0.5 * d1 * d2;
    System.out.println("the area of the rhombus is: " + area);
    sc.close();
}


    
}
