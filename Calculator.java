import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        System.out.println("\n1. Add\n2. Subtract\n3. Multiply\n4. Divide\nEnter choice: ");
        int choice = sc.nextInt();
        System.out.println("Bye!");
   }
}
