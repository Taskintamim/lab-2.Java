class Temperature {
    double celsius;
    Temperature(double c) {
        celsius = c;
    }
    double toFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }
    void setCelsius(double c) {
        celsius = c;
    }
    void display() {
        System.out.println(celsius + "蚓 = " + toFahrenheit() + "蚌");
    }
}
public class LabExercise19 {
    public static void main(String[] args) {
        Temperature t = new Temperature(25);
        t.display();
        t.setCelsius(100);
        t.display();
    }
}