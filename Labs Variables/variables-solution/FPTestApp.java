public class FPTestApp {
    public static void main (String args[]) {
        double x = 0.05;
        double y = x+x+x+x+x+x+x+x+x+x+x+x+x+x+x+x+x+x+x+x; // this will result in 1.0000000000000002
        y = (int) y;  // this casts the value of y into an integer (1) and then back as y is declared as double
        
        System.out.println(x); 
        System.out.println(y);
     }
} 
