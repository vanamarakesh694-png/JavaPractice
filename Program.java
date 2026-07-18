public class Program {
    public static int add(int x, int y) {
        return x + y;
    }

    public static void main(String[] args) {
        int x = 0;
        int y = 0;
        int result = add(x + 2, y + 4);
        System.out.println("The result is: " + result);
    }
}