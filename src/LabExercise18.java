class Course {
    String courseName;
    int capacity;
    int enrolled;
    Course(String name, int cap) {
        courseName = name;
        capacity = cap;
        enrolled = 0;
    }
    void enrollStudent() {
        if (enrolled < capacity) {
            enrolled++;
            System.out.println("Student enrolled successfully.");
        } else {
            System.out.println("Course is full!");
        }
    }
    void dropStudent() {
        if (enrolled > 0)
            enrolled--;
    }
    void showStatus() {
        System.out.println(courseName + " - Enrolled: " + enrolled + "/" + capacity);
    }
}
public class LabExercise18 {
    public static void main(String[] args) {
        Course c = new Course("Java Programming", 3);
        c.enrollStudent();
        c.enrollStudent();
        c.showStatus();
    }
}