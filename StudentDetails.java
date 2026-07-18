import java.util.Scanner;
public class StudentDetails{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter Roll No: ");
int roll=sc.nextInt();
sc.nextLine();
System.out.print("Enter Name: ");
String name=sc.nextLine();
System.out.print("Enter Branch: ");
String branch=sc.nextLine();
System.out.print("Enter Marks: ");
float marks=sc.nextFloat();
System.out.println("Roll No="+roll);
System.out.println("Name="+name);
System.out.println("Branch="+branch);
System.out.println("Marks="+marks);
sc.close();
}
}