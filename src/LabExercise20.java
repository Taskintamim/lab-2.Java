class Timer {
    int seconds;
    Timer(int s) {
        seconds = s;
    }
    void increase(int s) {
        seconds += s;
    }
    void decrease(int s) {
        if (seconds >= s)
            seconds -= s;
        else
            seconds = 0;
    }
    void display() {
        System.out.println("Timer: " + seconds + " seconds");
    }
}
public class LabExercise20 {
    public static void main(String[] args) {
        Timer t = new Timer(60);
        t.increase(30);
        t.display();
        t.decrease(100);
        t.display();
    }
}