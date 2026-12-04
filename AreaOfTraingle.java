import java.util.Scanner;
public class AreaOfTraingle {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        double b = sc.nextDouble();
        double h = sc.nextDouble();
        double area = 0.5 * b * h;
        System.out.println(area);
        sc.close();
    }
    
}
