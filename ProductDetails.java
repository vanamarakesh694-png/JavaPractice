import java.util.Scanner;
public class ProductDetails{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter Product ID: ");
int id=sc.nextInt();
sc.nextLine();
System.out.print("Enter Product Name: ");
String name=sc.nextLine();
System.out.print("Enter Price: ");
double price=sc.nextDouble();
System.out.print("Enter Quantity: ");
int qty=sc.nextInt();
System.out.println("Product ID="+id);
System.out.println("Product Name="+name);
System.out.println("Price="+price);
System.out.println("Quantity="+qty);
sc.close();
}
}