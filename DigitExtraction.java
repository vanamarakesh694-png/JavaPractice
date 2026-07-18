import java.util.Scanner;
public class DigitExtraction{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter a number: ");
int num=sc.nextInt();
int last=num%10;
System.out.println("Last Digit="+last);
sc.close();
}
}