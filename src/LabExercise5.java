class Students {
    int id;
    String name;
    double cgpa;
    Students(int i, String n, double c) {
        id = i;
        name = n;
        cgpa = c;
    }
    void display() {
        System.out.println(id + " - " + name + " - " + cgpa);
    }
}
public class LabExercise5 {
    public static void main(String[] args) {
        Students s1 = new Students(101, "Tamim", 3.75);
        Students s2 = new Students(102, "Tasfia", 3.60);
        s1.display();
        s2.display();
    }
}