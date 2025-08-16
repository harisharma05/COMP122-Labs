public class Factorial {
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        long n = scanner.nextLong();
        
        long factorial = 1;

        for(int i = 1; i <= n; i++) {
            factorial = factorial * i;
        }

        System.out.println(factorial);
    }
}