import java.util.Scanner;

public class Calculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the two values:");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        System.out.println("Sum" + (a+b));
        sc.close();
    }
    
}
