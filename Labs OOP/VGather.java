public class VGather{
    public static void main(String[] args) {
        System.out.println("How Many Students in Class?");
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int n = scanner.nextInt();
        Student[] studentArray = new Student[n];

        int totalGrade = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("Enter a Grade: ");
            int grade = scanner.nextInt();
            studentArray[i] = new Student();
            studentArray[i].updateGrade(grade);
            totalGrade += grade;
        }
        double mean = totalGrade / (double) n;
        System.out.println("The mean is " + mean);
        scanner.close();
    }   
}