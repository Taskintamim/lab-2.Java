import java.util.Scanner;

class Circle {
    double radius;
    void setRadius(double r) {
        radius = r;
    }
    double area() {
        return 3.1416 * radius * radius;
    }
}

public class LabExercise2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Circle c = new Circle();
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();
        c.setRadius(r);
        System.out.println("Area of Circle: " + c.area());
        sc.close();
    }
}
