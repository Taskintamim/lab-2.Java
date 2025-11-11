class Employee {
    int id;
    String name;
    double salary;
    Employee(int i, String n, double s) {
        id = i;
        name = n;
        salary = s;
    }
    void increaseSalary(double percent) {
        salary += salary * percent / 100;
    }
    void display() {
        System.out.println(id + " - " + name + " - Salary: " + salary);
    }
}
public class LabExercise15 {
    public static void main(String[] args) {
        Employee e = new Employee(101, "Taskin Billah Tamim", 30000);
        e.increaseSalary(10);
        e.display();
    }
}