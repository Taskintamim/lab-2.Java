class Box {
    double width, height, depth;
    Box(double w, double h, double d) {
        width = w;
        height = h;
        depth = d;
    }
    double volume() {
        return width * height * depth;
    }
}
public class LabExercise9 {
    public static void main(String[] args) {
        Box b1 = new Box(2, 3, 4);
        Box b2 = new Box(5, 6, 7);
        Box b3 = new Box(1.5, 2.0, 3.0);

        System.out.println("Volume 1: " + b1.volume());
        System.out.println("Volume 2: " + b2.volume());
        System.out.println("Volume 3: " + b3.volume());
    }
}