import java.util.Scanner;
public class AreaOfParalellogram {
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the base of the paralellogram:");
    double b = sc.nextDouble();
    System.out.println("enter the height of the paralellogram");
    double h = sc.nextDouble();
    double area = b * h;
    System.out.println("the area of the paralellogram is: " + area);
    sc.close();
}


    
}
