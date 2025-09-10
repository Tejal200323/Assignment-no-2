public class SchoolFeeSystem {
    public static void main(String[] args) {
        Student s1 = new Student("Anjali", "10th");
        Student s2 = new Student("Vikram", "12th");

        s1.printStudentDetails();
        s2.printStudentDetails();
    }
}

class Student {
    private String name;
    private String className;
    private static int tuitionFee;

    static {
        tuitionFee = 30000;
        System.out.println("School Tuition Fee Initialized: " + tuitionFee);
    }

    public Student(String name, String className) {
        this.name = name;
        this.className = className;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public static int getTuitionFee() {
        return tuitionFee;
    }

    public static void setTuitionFee(int fee) {
        tuitionFee = fee;
    }

    public void printStudentDetails() {
        System.out.println("Student: Name=" + name + ", Class=" + className + ", Tuition Fee=" + tuitionFee);
    }
}

