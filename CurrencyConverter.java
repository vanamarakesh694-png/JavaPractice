import java.util.Scanner;
public class CurrencyConverter{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter amount in Rupees: ");
double rupees=sc.nextDouble();
double dollars=rupees/83.0;
System.out.println("US Dollars="+dollars);
sc.close();
}
}