public class EmployeeNetSalaryDemo {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee("Anita", 25000);

        e1.printEmployeeDetails();
        e2.printEmployeeDetails();
    }
}

class Employee {
    private int id;
    private String name;
    private double basicSalary;
    private static int counter = 1001;

    public Employee() {
        this.id = counter++;
        this.name = "Unknown";
        this.basicSalary = 20000;
    }

    public Employee(String name, double basicSalary) {
        this.id = counter++;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double calculateNetSalary() {
        double hra = basicSalary * 0.10;
        double da = basicSalary * 0.05;
        double pf = basicSalary * 0.02;
        return basicSalary + hra + da - pf;
    }

    public void printEmployeeDetails() {
        System.out.println("Employee ID: " + id + ", Name: " + name + ", Basic Salary: " + basicSalary + ", Net Salary: " + calculateNetSalary());
    }
}

