import java.util.Scanner;
public class SecondsToHHMMSS{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter seconds: ");
int sec=sc.nextInt();
int h=sec/3600;
int m=(sec%3600)/60;
int s=sec%60;
System.out.println(h+":"+m+":"+s);
sc.close();
}
}