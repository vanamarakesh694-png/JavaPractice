import java.util.Scanner;
public class MenuInput{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("1.Add");
System.out.println("2.Subtract");
System.out.println("3.Multiply");
System.out.println("4.Divide");
System.out.print("Enter your choice: ");
int choice=sc.nextInt();
System.out.println("You selected option "+choice);
sc.close();
}
}