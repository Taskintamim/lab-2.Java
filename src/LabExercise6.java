class choturvhuj {
    double length;
    double width;
    choturvhuj(double length, double width) {
        this.length = length;
        this.width = width;
    }
    double area() {
        return length * width;
    }
}
public class LabExercise6 {
    public static void main(String[] args) {
        choturvhuj r = new choturvhuj(8, 4);
        System.out.println("Area: " + r.area());
    }
}