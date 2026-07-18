import java.util.Scanner;
public class ReadParagraph{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter paragraph (type END in a new line to stop):");
String paragraph="";
while(true){
String line=sc.nextLine();
if(line.equals("END"))
break;
paragraph+=line+"\n";
}
System.out.println("Paragraph:");
System.out.println(paragraph);
sc.close();
}
}