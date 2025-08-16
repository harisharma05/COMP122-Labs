public class Student {
    private boolean hasSubmitted;
    private int grade;
    private String name;
    private String email;
    private int yearOfBirth;
    private int enrolmentYear;
    private int studentId;

    public void updateGrade(int newGrade){
        if (grade > 100 || grade < 0){
            System.out.println("Enter a grade between 0-100.");
            return;
        }
        hasSubmitted = true;
        this.grade = grade;
        return;
    }

    public Student(){
        grade = 0;
        hasSubmitted = false;
    }

    public Student(String studentName, String newEmail, int newYear, int newStudentYear, int newStudentId){
        grade = 0;
        hasSubmitted = false;
        name = studentName;
        email = newEmail;
        yearOfBirth= newYear;
        enrolmentYear = newStudentYear;
        studentId = newStudentId;
    }

    public Student(String studentName, String newEmail, int newYear){
        grade = 0;
        hasSubmitted = false;
        name = studentName;
        email = newEmail;
        yearOfBirth = newYear;
    }

    public Student(String studentName, String newEmail, String newYear){
        grade = 0;
        hasSubmitted = false;
        name = studentName;
        email = newEmail;
        yearOfBirth = Integer.parseInt(newYear.split("/")[2]);
    }

    public String toString(){
        return "Student ID: " + studentId + ", Name: " + name + ", Email: " + email +
               ", Year of Birth: " + yearOfBirth + ", Enrolment Year: " + enrolmentYear;
    }

    public int getGrade(){return grade;}
    public String getName(){return name;}
    public String getEmail(){return email;}
    public int getEnrolmentYear(){return enrolmentYear;}
    public int getStudentId(){return studentId;}
    
    public static void main(String[] args){
        Student student1 = new Student("Alice", "alice@example.com", 2003, 2021, 1234567);
        Student student2 = new Student("Bob", "bob@example.com", 2002, 2020, 7654321);
        Student student3 = new Student("Emily", "emily@example.com", "01/06/1984");
        System.out.println(student1);
        System.out.println(student2);
        System.out.println(student3);
    }
}