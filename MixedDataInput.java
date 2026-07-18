import java.util.Scanner;
public class MixedDataInput{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter ID: ");
int id=sc.nextInt();
System.out.print("Enter Salary: ");
double salary=sc.nextDouble();
System.out.print("Enter Grade: ");
char grade=sc.next().charAt(0);
sc.nextLine();
System.out.print("Enter Name: ");
String name=sc.nextLine();
System.out.println("ID="+id);
System.out.println("Salary="+salary);
System.out.println("Grade="+grade);
System.out.println("Name="+name);
sc.close();
}
}