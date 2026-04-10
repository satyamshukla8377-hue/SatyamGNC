import java.util.Scanner;

public class Palin {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string: ");
        String st1 = sc.nextLine();

        String reverse = "";

        for (int i = st1.length() - 1; i >= 0; i--) {
            reverse = reverse + st1.charAt(i);
        }

        if (st1.equalsIgnoreCase(reverse)) {
            System.out.println(st1 + " is a palindrome");
        } else {
            System.out.println("Not palindrome");
        }

        sc.close();
    }
}