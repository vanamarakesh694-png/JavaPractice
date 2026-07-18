import java.util.Scanner;
public class DoubleInput{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter a double value: ");
double num=sc.nextDouble();
System.out.println("You entered: "+num);
sc.close();
}
}