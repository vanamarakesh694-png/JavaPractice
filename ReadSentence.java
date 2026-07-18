import java.util.Scanner;
public class ReadSentence{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter a sentence: ");
String sentence=sc.nextLine();
System.out.println("Sentence="+sentence);
sc.close();
}
}