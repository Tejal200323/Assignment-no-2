public class StudentMarksChecker {
    public static void main(String[] args) {
        Student student = new Student(1, "Rahul", 70);

        // Update marks
        student.setMarks(85);

        // Print student details
        student.printStudentDetails();
    }
}

class Student {
    private int rollNo;
    private String name;
    private int marks;

    public Student(int rollNo, String name, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public void printStudentDetails() {
        System.out.println("Student: Roll No=" + rollNo + ", Name=" + name + ", Marks=" + marks);
    }
}

