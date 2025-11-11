class Student {
    int id;
    String name;
    double cgpa;
    Student() {
        id = 0;
        name = "Unknown";
        cgpa = 0.0;
    }
    void display() {
        System.out.println(id + " - " + name + " - " + cgpa);
    }
}
public class LabExercise4 {
    public static void main(String[] args) {
        Student s = new Student();
        s.display();
    }
}