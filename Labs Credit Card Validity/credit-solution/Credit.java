public class Credit {
  public static void main(String[] args) {
    // This reads some number from the terminal.
    // Don't worry about this for now and just use the variable
    System.out.print("Number:");
    java.util.Scanner scanner = new java.util.Scanner(System.in);
    long number = scanner.nextLong();

    // do stuff here with the number
    String strNum = Long.toString(number);
    int length = strNum.length();
    long newNum = 0;
    int checkSum = 0;
    int digit;

    for (int i=length-2; i>=0; i=i-2) {
        digit = Integer.parseInt(strNum.substring(i, i+1));
        if (digit * 2 < 10)
            checkSum += digit * 2;
        else
            checkSum += 1 + (digit * 2) % 10;
    }
    for (int i=length-1; i>=0; i=i-2) {
        digit = Integer.parseInt(strNum.substring(i, i+1));
        checkSum += digit;
    }
    int fstDigit = Integer.parseInt(strNum.substring(0, 1));
    int fst2Digits = 10 * Integer.parseInt(strNum.substring(0, 1)) + Integer.parseInt(strNum.substring(1, 2));
    if (checkSum % 10 == 0) {
        if (length == 16) {
            if (fstDigit == 4) {
                System.out.println("VISA");
            } else if (fst2Digits > 50 && fst2Digits < 56) {
                System.out.println("MASTERCARD");
            } else {
                System.out.println("INVALID");
            }
        } else if (length == 15 && (fst2Digits == 34 || fst2Digits == 37)) {
            System.out.println("AMEX");
        } else if (length == 13 && fstDigit == 4) {
            System.out.println("VISA");
        } else {
            System.out.println("INVALID");
        }
    }
    else {
        System.out.println("INVALID");
    }
  }
}
