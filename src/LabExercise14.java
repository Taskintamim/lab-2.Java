class Car {
    String brand;
    String color;
    int speed;
    Car(String b, String c) {
        brand = b;
        color = c;
        speed = 0;
    }
    void accelerate(int value) {
        speed += value;
    }
    void brake(int value) {
        speed -= value;
        if (speed < 0) speed = 0;
    }
    void display() {
        System.out.println(brand + " (" + color + ") - Current Speed: " + speed + " km/h");
    }
}
public class LabExercise14 {
    public static void main(String[] args) {
        Car c = new Car("Toyota Supra", "Black");
        c.accelerate(40);
        c.display();
        c.brake(15);
        c.display();
    }
}