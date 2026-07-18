public class EMI{
public static void main(String[] args){
double p=100000;
double r=10.0/(12*100);
int n=12;
double emi=(p*r*Math.pow(1+r,n))/(Math.pow(1+r,n)-1);
System.out.println("EMI="+emi);
}
}