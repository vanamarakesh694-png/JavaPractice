public class GstCalculation{
public static void main(String[] args){
double price=1000;
double gst=18;
double gstAmount=price*gst/100;
double total=price+gstAmount;
System.out.println("Price="+price);
System.out.println("GST="+gst+"%");
System.out.println("GST Amount="+gstAmount);
System.out.println("Total Amount="+total);
}
}