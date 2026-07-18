public class ProfitLoss {
public static void main(String[] args) {
int costPrice=500;
int sellingPrice=400;
if(sellingPrice>costPrice) {
System.out.println("Profit = " + (sellingPrice - costPrice));
        } else if (costPrice > sellingPrice) {
            System.out.println("Loss = " + (costPrice - sellingPrice));
        } else {
            System.out.println("No Profit No Loss");
        }
    }
}