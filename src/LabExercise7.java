class Cube {
    double side;
    Cube(double side) {
        this.side = side;
    }
    double volume() {
        return side * side * side;
    }
}
public class LabExercise7 {
    public static void main(String[] args) {
        Cube c = new Cube(5);
        System.out.println("Volume of Cube: " + c.volume());
    }
}