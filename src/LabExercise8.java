class Temp {
    int id;
    Temp(int id) {
        this.id = id;
        System.out.println("Object " + id + " created");
    }
    protected void finalize() {
        System.out.println("Object " + id + " destroyed");
    }
}
public class LabExercise8 {
    public static void main(String[] args) {
        Temp t1 = new Temp(1);
        Temp t2 = new Temp(2);
        t1 = null;
        t2 = null;
        System.gc();
        System.out.println("End of main()");
    }
}