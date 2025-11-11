class Boxs {
    double width, height, depth;
}

public class LabExercise3 {
    public static void main(String[] args) {
        Boxs b1 = new Boxs();
        b1.width = 2;
        b1.height = 3;
        b1.depth = 4;
        Boxs b2 = b1;
        b2.height = 10;
        System.out.println("Height of box-1: " + b1.height);
    }
}
