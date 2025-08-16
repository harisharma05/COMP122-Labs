public class LeapYear {
  public static void main(String[] args) {

    /**
     * The following reads the first commandline argument.
     *
     * CAUTION! for this to succeed, you will have to run your program as "java LeapYear N",
     * where N is a valid integer literal!
     */
    int year = Integer.parseInt(args[0]);

    boolean leapYear = true; // Your code here
    if (year % 4 == 0) {
      System.out.println("This is a Leap Year");
      leapYear = true;
    }
    else {
      System.out.println("This is not a Leap Year");
      leapYear = false;
    }
    // output
    System.out.println(leapYear);
  }
}
