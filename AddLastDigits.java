import java.util.Scanner;
public class AddLastDigits {
    public static int addLastDigits(int i1, int i2) {
        int lastDigit1=Math.abs(i1 % 10);
        int lastDigit2=Math.abs(i2 % 10);
        return lastDigit1 + lastDigit2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int i1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int i2 = sc.nextInt();
        int result = addLastDigits(i1,i2);
        System.out.println("Sum of last digits: " + result);
        sc.close();
    }
}