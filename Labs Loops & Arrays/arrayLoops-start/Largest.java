public class Largest {
    public static void main(String[] args) {
        System.out.print("Length of Array: ");
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int n = scanner.nextInt();
        int[] myArray = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter an integer: ");
            myArray[i] = scanner.nextInt();
        }

        int largestValue = myArray[0];

        for (int i = 0; i < n; i++) {
            if (myArray[i] > largestValue) {
                largestValue = myArray[i];
            }
        }

        System.out.println(largestValue);
    }
}
