import java.util.Scanner;
public class MultipleInputs{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter int,float,double,char,string: ");
int i=sc.nextInt();
float f=sc.nextFloat();
double d=sc.nextDouble();
char c=sc.next().charAt(0);
sc.nextLine();
String s=sc.nextLine();
System.out.println("Integer="+i);
System.out.println("Float="+f);
System.out.println("Double="+d);
System.out.println("Character="+c);
System.out.println("String="+s);
sc.close();
}
}